package ies.puesto.juegos.error;

/** Se lanza cuando la petición choca con una regla de la plataforma: por ejemplo, un título repetido. Se convierte en un 409. */
public class ConflictoException extends RuntimeException {
    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}
