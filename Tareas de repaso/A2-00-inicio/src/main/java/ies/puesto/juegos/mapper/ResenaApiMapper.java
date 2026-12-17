package ies.puesto.juegos.mapper;

import ies.puesto.juegos.api.ResenaRequest;
import ies.puesto.juegos.api.ResenaResponse;
import ies.puesto.juegos.model.Resena;
import java.util.List;

/** Traduce entre los DTO de reseñas y el modelo de dominio. Sigue el mismo modelo que JuegoApiMapper. */
public final class ResenaApiMapper {

    private ResenaApiMapper() {
    }

    /** ResenaRequest → Resena nueva (sin id) del juego indicado. */
    public static Resena aDominio(long juegoId, String autor, ResenaRequest peticion) {
        String comentario = peticion.comentario() == null ? "" : peticion.comentario().strip();
        return new Resena(null, juegoId, autor, peticion.puntuacion(), comentario);
    }

    /** Resena → ResenaResponse. */
    public static ResenaResponse aRespuesta(Resena resena) {
        return new ResenaResponse(resena.getId(), resena.getJuegoId(), resena.getAutor(),
                resena.getPuntuacion(), resena.getComentario());
    }

    public static List<ResenaResponse> aRespuestas(List<Resena> resenas) {
        return resenas.stream().map(ResenaApiMapper::aRespuesta).toList();
    }
}
