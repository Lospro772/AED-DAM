package ies.puesto.juegos.repository;

/** Error al leer o escribir el almacenamiento. Envuelve la IOException original (como en la ruta de ficheros). */
public class RepositoryException extends RuntimeException {

    public RepositoryException(String message) {
        super(message);
    }

    public RepositoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
