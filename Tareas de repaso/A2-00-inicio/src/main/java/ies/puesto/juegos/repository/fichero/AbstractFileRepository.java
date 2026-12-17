package ies.puesto.juegos.repository.fichero;

import ies.puesto.juegos.repository.IRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * El CRUD común de la ruta de ficheros: las entidades viven en memoria y cada cambio se escribe
 * en el fichero. Las subclases solo saben leer y escribir su formato (CSV, JSON o XML).
 *
 * Cambios respecto a la ruta de ficheros, marcados con NUEVO:
 *  - create asigna el id y devuelve la entidad guardada;
 *  - los métodos son synchronized porque a una API llegan varias peticiones a la vez.
 */
public abstract class AbstractFileRepository<T, ID> implements IRepository<T, ID> {
    protected final Path path;
    protected List<T> entities;
    private final Function<T, ID> idExtractor;

    protected AbstractFileRepository(Path path, Function<T, ID> idExtractor) {
        this.path = path;
        this.idExtractor = idExtractor;
        this.entities = new ArrayList<>();
    }

    /** Lee todas las entidades del fichero. */
    protected abstract List<T> readAll();

    /** Escribe todas las entidades en el fichero, sustituyendo lo que hubiera. */
    protected abstract void writeAll(List<T> entities);

    /** NUEVO: devuelve una copia de la entidad con el siguiente id libre. */
    protected abstract T assignId(T entity, List<T> current);

    @Override
    public synchronized List<T> findAll() {
        return List.copyOf(entities);
    }

    @Override
    public synchronized Optional<T> findById(ID id) {
        return entities.stream()
                .filter(entity -> Objects.equals(idExtractor.apply(entity), id))
                .findFirst();
    }

    @Override
    public synchronized T create(T entity) {
        T withId = assignId(entity, entities);   // NUEVO
        List<T> updated = new ArrayList<>(entities);
        updated.add(withId);
        persist(updated);
        return withId;
    }

    @Override
    public synchronized boolean update(T entity) {
        ID id = idExtractor.apply(entity);
        List<T> updated = new ArrayList<>(entities);
        for (int i = 0; i < updated.size(); i++) {
            if (Objects.equals(idExtractor.apply(updated.get(i)), id)) {
                updated.set(i, entity);
                persist(updated);
                return true;
            }
        }
        return false;
    }

    @Override
    public synchronized boolean delete(ID id) {
        List<T> updated = new ArrayList<>(entities);
        boolean removed = updated.removeIf(entity -> Objects.equals(idExtractor.apply(entity), id));
        if (removed) {
            persist(updated);
        }
        return removed;
    }

    /** Primero se escribe el fichero; si falla, la memoria no cambia. */
    private void persist(List<T> updated) {
        writeAll(updated);
        entities = new ArrayList<>(updated);
    }

    protected void createParentDirectories() throws IOException {
        Path parent = path.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
    }
}
