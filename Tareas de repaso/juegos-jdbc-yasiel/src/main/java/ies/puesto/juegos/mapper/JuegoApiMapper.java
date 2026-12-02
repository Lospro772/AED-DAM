package ies.puesto.juegos.mapper;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.ResumenCategoria;


public final class JuegoApiMapper {
    private JuegoApiMapper() {}

    public static DatosJuego toDomain(JuegoRequest request) {
        return new DatosJuego(
                request.nombre(),
                request.categoria(),
                request.precioCentimos(),
                request.minJugadores(),
                request.maxJugadores(),
                request.duracionMinutos()
        );
    }

    public static JuegoResponse toApi(Juego juego) {
        return new JuegoResponse(
                juego.getIdentificador(),
                juego.getTitulo(),
                juego.getGenero(),
                juego.getCosteEnCentimos(),
                juego.getJugadoresMinimos(),
                juego.getJugadoresMaximos(),
                juego.getMinutosDePartida()
        );
    }

    public static ResumenCategoriaResponse toApi(ResumenCategoria resumen) {
        return new ResumenCategoriaResponse(resumen.genero(), resumen.totalJuegos());
    }
}
