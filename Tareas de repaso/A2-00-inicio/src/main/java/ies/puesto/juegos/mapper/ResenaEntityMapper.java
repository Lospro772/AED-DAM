package ies.puesto.juegos.mapper; 

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.entity.ResenaEntity;

import ies.puesto.juegos.model.Resena;

public final class ResenaEntityMapper {

    private ResenaEntityMapper() {
    }

    public static Resena aDominio(ResenaEntity entidad) {
        return new Resena(entidad.getId(), entidad.getJuego().getId(), entidad.getAutor(),
                entidad.getPuntuacion(), entidad.getComentario());
    }

    public static ResenaEntity aEntidadNueva(Resena resena, JuegoEntity juego) {
        return new ResenaEntity(juego, resena.getAutor(), resena.getPuntuacion(), resena.getComentario());
    }
}
