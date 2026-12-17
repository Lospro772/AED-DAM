package ies.puesto.juegos.error;

/** Se lanza cuando se pide un juego o una reseña que no existe. Se convierte en un 404. */
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
