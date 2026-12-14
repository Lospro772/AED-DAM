package ies.puesto.talleres.service;

import ies.puesto.talleres.repository.ITallerRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static ies.puesto.talleres.soporte.TalleresPrueba.comprobarCampos;
import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;
import static ies.puesto.talleres.soporte.TalleresPrueba.tallerValido;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TallerServiceTest {

    private final ITallerRepository repository = mock(ITallerRepository.class);
    private final TallerService service = new TallerService(repository);

    @Test
    void debeDelegarElListado() {
        var taller = tallerValido(42L);
        when(repository.listar()).thenReturn(List.of(taller));

        assertThat(service.listar()).containsExactly(taller);
        verify(repository).listar();
    }

    @Test
    void debeConsultarPorIdYPropagarLaAusencia() {
        var taller = tallerValido(42L);
        when(repository.buscarPorId(42L)).thenReturn(Optional.of(taller));
        when(repository.buscarPorId(9999L)).thenReturn(Optional.empty());

        assertThat(service.buscarPorId(42L)).contains(taller);
        assertThat(service.buscarPorId(9999L)).isEmpty();
    }

    @Test
    void debeCrearElTallerConLaClaveDelRepositorio() {
        var datos = datosValidos();
        when(repository.crear(datos)).thenReturn(84L);

        comprobarCampos(service.crear(datos), 84L, datos);
        verify(repository).crear(datos);
    }

    @Test
    void debeDelegarLaActualizacionYPropagarLaAusencia() {
        var datos = datosValidos();
        var taller = tallerValido(42L);
        when(repository.actualizar(42L, datos)).thenReturn(Optional.of(taller));
        when(repository.actualizar(9999L, datos)).thenReturn(Optional.empty());

        assertThat(service.actualizar(42L, datos)).contains(taller);
        assertThat(service.actualizar(9999L, datos)).isEmpty();
    }

    @Test
    void debePropagarElResultadoDelBorrado() {
        when(repository.eliminar(42L)).thenReturn(true);
        when(repository.eliminar(9999L)).thenReturn(false);

        assertThat(service.eliminar(42L)).isTrue();
        assertThat(service.eliminar(9999L)).isFalse();
        verify(repository).eliminar(42L);
        verify(repository).eliminar(9999L);
    }

    @Test
    void debeDelegarLaBusquedaPorNombreLiteral() {
        var taller = tallerValido(42L);
        when(repository.buscarPorNombre("%_")).thenReturn(List.of(taller));

        assertThat(service.buscarPorNombre("%_")).containsExactly(taller);
        verify(repository).buscarPorNombre("%_");
    }

    @Test
    void debeDelegarLaBusquedaConCategoriaYDuracion() {
        var taller = tallerValido(42L);
        when(repository.buscarPorCategoriaYDuracion("Cerámica", 60)).thenReturn(List.of(taller));

        assertThat(service.buscarPorCategoriaYDuracion("Cerámica", 60)).containsExactly(taller);
        verify(repository).buscarPorCategoriaYDuracion("Cerámica", 60);
    }

    @Test
    void debeDelegarLaBusquedaIndividualConAmbosFiltros() {
        var taller = tallerValido(42L);
        when(repository.buscarMasBaratoParaGrupo(5, 60)).thenReturn(Optional.of(taller));
        when(repository.buscarMasBaratoParaGrupo(5, 1)).thenReturn(Optional.empty());

        assertThat(service.buscarMasBaratoParaGrupo(5, 60)).contains(taller);
        assertThat(service.buscarMasBaratoParaGrupo(5, 1)).isEmpty();
    }
}
