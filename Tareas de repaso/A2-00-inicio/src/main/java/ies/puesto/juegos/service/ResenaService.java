package ies.puesto.juegos.service;

import ies.puesto.juegos.error.RecursoNoEncontradoException;
import ies.puesto.juegos.model.Resena;
import ies.puesto.juegos.repository.IJuegoRepository;
import ies.puesto.juegos.repository.IResenaRepository;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/** Reglas de las reseñas: solo se puede reseñar un juego que existe. */
@Service
@Profile("jpa")
public class ResenaService {
    private final IJuegoRepository juegos;
    private final IResenaRepository resenas;

    public ResenaService(IJuegoRepository juegos, IResenaRepository resenas) {
        this.juegos = juegos;
        this.resenas = resenas;
    }

    public List<Resena> listar(long juegoId) {
        exigirJuego(juegoId);
        return resenas.findByJuego(juegoId);
    }

    public Resena buscar(long juegoId, long resenaId) {
        return resenas.findById(juegoId, resenaId).orElseThrow(() ->
                new RecursoNoEncontradoException("El juego " + juegoId + " no tiene ninguna reseña con id " + resenaId + "."));
    }

    public Resena escribir(Resena nueva) {
        exigirJuego(nueva.getJuegoId());
        return resenas.create(nueva);
    }

    private void exigirJuego(long juegoId) {
        if (juegos.findById(juegoId).isEmpty()) {
            throw new RecursoNoEncontradoException("No existe ningún juego con id " + juegoId + ".");
        }
    }
}
