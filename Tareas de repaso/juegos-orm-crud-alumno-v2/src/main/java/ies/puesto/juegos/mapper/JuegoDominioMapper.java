package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

public final class JuegoDominioMapper {
    private JuegoDominioMapper() {
    }

    public static Juego aJuego(long id, DatosJuego datos) {
        return new Juego(id, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());
    }
}
