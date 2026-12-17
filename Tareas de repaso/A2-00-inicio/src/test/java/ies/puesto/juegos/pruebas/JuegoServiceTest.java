package ies.puesto.juegos.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ies.puesto.juegos.error.ConflictoException;
import ies.puesto.juegos.error.RecursoNoEncontradoException;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.JuegoService;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias del servicio: sin Spring, sin HTTP y sin base de datos. Tardan milisegundos.
 * Ejecuta: mvn test -Dtest=JuegoServiceTest
 */
class JuegoServiceTest {
    private RepositorioFalso repositorio;
    private JuegoService servicio;

    @BeforeEach
    void preparar() {
        // Arrange común: un servicio nuevo con un repositorio vacío antes de cada prueba
        repositorio = new RepositorioFalso();
        servicio = new JuegoService(repositorio);
    }

    private static Juego juego(String titulo) {
        return new Juego(null, titulo, "Aventura", new BigDecimal("9.99"), "Lumen Games");
    }

    @Test
    void crearDevuelveElJuegoConId() {
        // Act
        Juego creado = servicio.crear(juego("Castillo de Bits"));
        // Assert
        assertEquals(1L, creado.getId());
        assertEquals("Castillo de Bits", creado.getTitulo());
    }

    @Test
    void buscarUnJuegoQueNoExisteLanza404() {
        assertThrows(RecursoNoEncontradoException.class, () -> servicio.buscar(99));
    }

    @Test
    void crearConUnTituloRepetidoLanza409YNoGuarda() {
        servicio.crear(juego("Órbita Cero"));
        assertThrows(ConflictoException.class, () -> servicio.crear(juego("órbita cero")));
        assertEquals(1, repositorio.getCreaciones());
    }

    @Test
    void actualizarConSuPropioTituloNoEsConflicto() {
        Juego creado = servicio.crear(juego("Rally Nebulosa"));
        Juego cambiado = servicio.actualizar(creado.getId(), juego("Rally Nebulosa"));
        assertEquals(creado.getId(), cambiado.getId());
    }

    @Test
    void eliminarUnJuegoQueNoExisteLanza404() {
        assertThrows(RecursoNoEncontradoException.class, () -> servicio.eliminar(42));
    }
}
