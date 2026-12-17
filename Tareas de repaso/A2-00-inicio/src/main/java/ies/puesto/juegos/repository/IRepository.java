package ies.puesto.juegos.repository;

import java.util.List;
import java.util.Optional;

/**
 * El contrato CRUD de la ruta de ficheros, con un cambio: create devuelve la entidad guardada,
 * porque en una API el identificador lo asigna el almacenamiento, no el cliente.
 */
public interface IRepository<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    /** Guarda una entidad nueva (sin id) y la devuelve con el id asignado. */
    T create(T entity);

    /** Sustituye la entidad con el mismo id. Devuelve false si no existía. */
    boolean update(T entity);

    /** Devuelve false si no había ninguna entidad con ese id. */
    boolean delete(ID id);
}
