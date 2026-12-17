package ies.puesto.juegos.pruebas;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio falso para probar el servicio sin Spring ni almacenamiento: guarda los juegos en una lista
 * y cuenta cuántas veces se ha llamado a create. No necesitas tocar este archivo.
 */
class RepositorioFalso implements IJuegoRepository {
    private final List<Juego> juegos = new ArrayList<>();
    private long siguienteId = 1;
    private int creaciones;

    @Override
    public List<Juego> findAll() {
        return List.copyOf(juegos);
    }

    @Override
    public Optional<Juego> findById(Long id) {
        return juegos.stream().filter(juego -> juego.getId().equals(id)).findFirst();
    }

    @Override
    public Juego create(Juego juego) {
        creaciones++;
        Juego conId = juego.conId(siguienteId++);
        juegos.add(conId);
        return conId;
    }

    @Override
    public boolean update(Juego juego) {
        for (int i = 0; i < juegos.size(); i++) {
            if (juegos.get(i).getId().equals(juego.getId())) {
                juegos.set(i, juego);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Long id) {
        return juegos.removeIf(juego -> juego.getId().equals(id));
    }

    /** Cuántas veces se ha llamado a create: sirve para comprobar que el servicio no guarda lo que no debe. */
    int getCreaciones() {
        return creaciones;
    }
}
