package ies.puesto.juegos.service;

import ies.puesto.juegos.error.ConflictoException;
import ies.puesto.juegos.error.RecursoNoEncontradoException;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Reglas de la plataforma. Trabaja con el modelo Juego y con la interfaz IJuegoRepository:
 * no cambia aunque cambie el almacenamiento.
 */
@Service
public class JuegoService {
    private final IJuegoRepository repositorio;

    public JuegoService(IJuegoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Juego> listar() {
        return repositorio.findAll();
    }

    public Juego buscar(long id) {
        return repositorio.findById(id).orElseThrow(() -> noEncontrado(id));
    }

    public Juego crear(Juego nuevo) {
        if (existeTitulo(nuevo.getTitulo(), null)) {
            throw new ConflictoException("Ya existe un juego con el título «" + nuevo.getTitulo() + "».");
        }
        Juego creado = repositorio.create(nuevo);
        return creado;
    }

    public Juego actualizar(long id, Juego datos) {
        if (existeTitulo(datos.getTitulo(), id)) {
            throw new ConflictoException("Ya existe otro juego con el título «" + datos.getTitulo() + "».");
        }
        Juego conId = datos.conId(id);
        if (!repositorio.update(conId)) {
            throw noEncontrado(id);
        }
        return conId;
    }

    public void eliminar(long id) {
        if (!repositorio.delete(id)) {
            throw noEncontrado(id);
        }
    }

    /** true si hay un juego con ese título (sin distinguir mayúsculas) que no sea el del id indicado. */
    private boolean existeTitulo(String titulo, Long excepto) {
        return repositorio.findAll().stream()
                .anyMatch(juego -> juego.getTitulo().equalsIgnoreCase(titulo) && !juego.getId().equals(excepto));
    }

    private RecursoNoEncontradoException noEncontrado(long id) {
        return new RecursoNoEncontradoException("No existe ningún juego con id " + id + ".");
    }
}
