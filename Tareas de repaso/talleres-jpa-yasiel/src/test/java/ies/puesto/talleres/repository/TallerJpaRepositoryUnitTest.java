package ies.puesto.talleres.repository;

import ies.puesto.talleres.entity.TallerEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TallerJpaRepositoryUnitTest {

    private final TallerSpringDataRepository entidades = mock(TallerSpringDataRepository.class);
    private final TallerJpaRepository repository = new TallerJpaRepository(entidades);

    @Test
    void debePedirSoloElPrimerCandidatoAlRepositorioJpa() {
        var pagina = PageRequest.of(0, 1);
        when(entidades.buscarCandidatosParaGrupo(6, 60, pagina)).thenReturn(List.of());

        assertThat(repository.buscarMasBaratoParaGrupo(6, 60)).isEmpty();
        verify(entidades).buscarCandidatosParaGrupo(6, 60, pagina);
    }

    @Test
    void debeDevolverElIdGeneradoPorJpa() {
        when(entidades.save(any(TallerEntity.class))).thenAnswer(invocacion -> {
            TallerEntity entidad = invocacion.getArgument(0);
            assertThat(entidad.getId()).isNull();
            assertThat(entidad.getNombre()).isEqualTo(datosValidos().nombreSolicitado());
            ReflectionTestUtils.setField(entidad, "id", 84L);
            return entidad;
        });

        assertThat(repository.crear(datosValidos())).isEqualTo(84L);
        verify(entidades).save(any(TallerEntity.class));
    }

    @ParameterizedTest
    @CsvSource({"0, false", "1, true"})
    void debeDevolverSiSeEliminoElTaller(int filas, boolean eliminado) {
        when(entidades.eliminarPorId(42L)).thenReturn(filas);

        assertThat(repository.eliminar(42L)).isEqualTo(eliminado);
        verify(entidades).eliminarPorId(42L);
    }
}
