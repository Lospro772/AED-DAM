package ies.puesto.talleres.soporte;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.core.io.ClassPathResource;

import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

public final class TalleresPrueba {

    private TalleresPrueba() {
    }

    public static DatosTaller datosValidos() {
        return new DatosTaller("Cianotipia de barrio", "Fotografía", 2375, 2, 7, 43);
    }

    public static Taller tallerValido(long id) {
        return new Taller(id, "Cianotipia de barrio", "Fotografía", 2375, 2, 7, 43);
    }

    public static void comprobarCampos(Taller taller, long id, DatosTaller datos) {
        assertThat(taller).isNotNull();
        assertThat(taller.getIdentificador()).isEqualTo(id);
        assertThat(taller.getTitulo()).isEqualTo(datos.nombreSolicitado());
        assertThat(taller.getCategoriaCultural()).isEqualTo(datos.categoriaSolicitada());
        assertThat(taller.getCosteEnCentimos()).isEqualTo(datos.precioSolicitado());
        assertThat(taller.getParticipantesMinimos()).isEqualTo(datos.minParticipantesSolicitado());
        assertThat(taller.getParticipantesMaximos()).isEqualTo(datos.maxParticipantesSolicitado());
        assertThat(taller.getMinutosDeSesion()).isEqualTo(datos.duracionSolicitada());
    }

    public static String urlSqlite(Path archivo) {
        return "jdbc:sqlite:" + archivo.toAbsolutePath();
    }

    public static DriverManagerDataSource prepararBase(String url) {
        var dataSource = new DriverManagerDataSource(url);
        new ResourceDatabasePopulator(new ClassPathResource("talleres-prueba.sql")).execute(dataSource);
        return dataSource;
    }
}
