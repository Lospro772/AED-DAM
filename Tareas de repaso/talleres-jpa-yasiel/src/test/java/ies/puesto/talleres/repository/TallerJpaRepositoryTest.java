package ies.puesto.talleres.repository;

import ies.puesto.talleres.model.Taller;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Path;
import java.util.Map;

import static ies.puesto.talleres.soporte.TalleresPrueba.comprobarCampos;
import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;
import static ies.puesto.talleres.soporte.TalleresPrueba.prepararBase;
import static ies.puesto.talleres.soporte.TalleresPrueba.urlSqlite;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(showSql = false)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TallerJpaRepository.class)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class TallerJpaRepositoryTest {

    @TempDir
    static Path directorio;

    @Autowired
    private JdbcTemplate jdbc;

    @Autowired
    private TallerJpaRepository repository;

    @DynamicPropertySource
    static void usarSqliteTemporal(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", TallerJpaRepositoryTest::urlDePruebas);
    }

    @BeforeEach
    void restaurarBaseDePruebas() {
        prepararBase(urlDePruebas());
    }

    private static String urlDePruebas() {
        return urlSqlite(directorio.resolve("talleres.sqlite3"));
    }

    @Test
    void debeListarPorIdAscendenteYDevolverListaVacia() {
        assertThat(repository.listar()).extracting(Taller::getIdentificador)
                .containsExactly(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L);

        jdbc.update("DELETE FROM talleres");

        assertThat(repository.listar()).isEmpty();
    }

    @Test
    void debeRecuperarLosSieteCamposYDevolverOptionalVacio() {
        assertThat(repository.buscarPorId(3L)).hasValueSatisfying(taller -> {
            assertThat(taller.getIdentificador()).isEqualTo(3L);
            assertThat(taller.getTitulo()).isEqualTo("Fotografía nocturna");
            assertThat(taller.getCategoriaCultural()).isEqualTo("Fotografía");
            assertThat(taller.getCosteEnCentimos()).isEqualTo(2900);
            assertThat(taller.getParticipantesMinimos()).isEqualTo(1);
            assertThat(taller.getParticipantesMaximos()).isEqualTo(4);
            assertThat(taller.getMinutosDeSesion()).isEqualTo(45);
        });
        assertThat(repository.buscarPorId(9999L)).isEmpty();
    }

    @Test
    void debePersistirYDevolverElIdGenerado() {
        jdbc.update("UPDATE talleres SET id = ? WHERE id = ?", 50L, 10L);

        long id = repository.crear(datosValidos());

        assertThat(id).isGreaterThan(50L);
        comprobarFilaGuardada(id);
        assertThat(numeroDeFilas()).isEqualTo(11);
    }

    @Test
    void debeActualizarLosSeisCamposSinCambiarElId() {
        var vecino = jdbc.queryForMap("SELECT * FROM talleres WHERE id = 4");

        var resultado = repository.actualizar(3L, datosValidos());

        assertThat(resultado).hasValueSatisfying(taller -> comprobarCampos(taller, 3L, datosValidos()));
        comprobarFilaGuardada(3L);
        assertThat(jdbc.queryForMap("SELECT * FROM talleres WHERE id = 4")).isEqualTo(vecino);
        assertThat(numeroDeFilas()).isEqualTo(10);
    }

    @Test
    void debeDevolverVacioAlActualizarUnIdAusenteSinInsertar() {
        assertThat(repository.actualizar(9999L, datosValidos())).isEmpty();

        assertThat(numeroDeFilas()).isEqualTo(10);
        assertThat(jdbc.queryForList("SELECT id FROM talleres WHERE nombre = ?", "Cianotipia de barrio")).isEmpty();
    }

    @Test
    void debeEliminarSoloElTallerIndicadoYDevolverFalseAlRepetir() {
        assertThat(repository.eliminar(3L)).isTrue();
        assertThat(jdbc.queryForList("SELECT id FROM talleres WHERE id = 3")).isEmpty();
        assertThat(jdbc.queryForList("SELECT id FROM talleres WHERE id = 4")).hasSize(1);
        assertThat(repository.eliminar(3L)).isFalse();
        assertThat(numeroDeFilas()).isEqualTo(9);
    }

    @Test
    void debeBuscarFragmentosLiteralesConMayusculasYTildes() {
        agregarTaller(21, "Fotografia analógica", "Fotografía", 100, 1, 4, 25);

        assertThat(repository.buscarPorNombre("Arcilla")).extracting(Taller::getIdentificador)
                .containsExactly(1L, 2L, 5L, 8L);
        assertThat(repository.buscarPorNombre("arcilla")).isEmpty();
        assertThat(repository.buscarPorNombre("tografía")).extracting(Taller::getIdentificador)
                .containsExactly(3L);
        assertThat(repository.buscarPorNombre("tografia")).extracting(Taller::getIdentificador)
                .containsExactly(21L);
    }

    @Test
    void debeTratarPorcentajeYGuionBajoComoLiterales() {
        agregarTaller(21, "Estampa 100%_Nítida", "Grabado", 100, 1, 4, 25);
        agregarTaller(22, "Estampa 100XA Nítida", "Grabado", 100, 1, 4, 25);
        agregarTaller(23, "L'estampe", "Grabado", 100, 1, 4, 25);

        assertThat(repository.buscarPorNombre("%")).extracting(Taller::getIdentificador).containsExactly(21L);
        assertThat(repository.buscarPorNombre("_")).extracting(Taller::getIdentificador).containsExactly(21L);
        assertThat(repository.buscarPorNombre("'estampe")).extracting(Taller::getIdentificador)
                .containsExactly(23L);
    }

    @Test
    void debeIncluirElLimiteDeDuracionYDesempatarPorId() {
        agregarTaller(21, "Variante", "cerámica", 100, 1, 4, 20);
        agregarTaller(22, "Torno prolongado", "Cerámica", 100, 1, 4, 76);

        assertThat(repository.buscarPorCategoriaYDuracion("Cerámica", 75))
                .extracting(Taller::getIdentificador).containsExactly(5L, 2L, 8L, 10L, 1L);
        assertThat(repository.buscarPorCategoriaYDuracion("Teatro", 60)).isEmpty();
    }

    @Test
    void debeElegirElMasBaratoQueCumplaAmbasCotasYLaDuracion() {
        agregarTaller(21, "Mínimo alto", "Grabado", 1, 4, 6, 25);
        agregarTaller(22, "Máximo bajo", "Grabado", 2, 1, 2, 25);
        agregarTaller(23, "Demasiado largo", "Grabado", 3, 1, 4, 36);

        assertThat(repository.buscarMasBaratoParaGrupo(3, 35))
                .hasValueSatisfying(taller -> assertThat(taller.getIdentificador()).isEqualTo(6L));
    }

    @Test
    void debeAceptarLosLimitesExactosYDevolverVacioSinCandidatos() {
        assertThat(repository.buscarMasBaratoParaGrupo(6, 25))
                .hasValueSatisfying(taller -> assertThat(taller.getIdentificador()).isEqualTo(6L));
        assertThat(repository.buscarMasBaratoParaGrupo(5, 24)).isEmpty();
    }

    @Test
    void debeExcluirElTallerMasBaratoQueNoAdmiteAlGrupoYDesempatarPorId() {
        assertThat(repository.buscarMasBaratoParaGrupo(6, 60))
                .hasValueSatisfying(taller -> assertThat(taller.getIdentificador()).isEqualTo(2L));
    }

    private void comprobarFilaGuardada(long id) {
        assertThat(jdbc.queryForMap("SELECT * FROM talleres WHERE id = ?", id))
                .containsAllEntriesOf(Map.of(
                        "nombre", "Cianotipia de barrio",
                        "categoria", "Fotografía",
                        "precio_centimos", 2375,
                        "min_participantes", 2,
                        "max_participantes", 7,
                        "duracion_minutos", 43
                ));
    }

    private int numeroDeFilas() {
        return jdbc.queryForObject("SELECT count(*) FROM talleres", Integer.class);
    }

    private void agregarTaller(long id, String nombre, String categoria, int precio,
                              int minimo, int maximo, int duracion) {
        jdbc.update("""
                INSERT INTO talleres
                (id, nombre, categoria, precio_centimos, min_participantes, max_participantes, duracion_minutos)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """, id, nombre, categoria, precio, minimo, maximo, duracion);
    }
}
