package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.entity.JuegoEntity;

public final class JuegoEntityMapper {
    private JuegoEntityMapper() {
    }

    public static Juego toDomain(JuegoEntity entity) {
        return new Juego(entity.getIdFila(), entity.getNombreFila(), entity.getCategoriaFila(), entity.getPrecioFila(), entity.getMinJugadoresFila(), entity.getMaxJugadoresFila(), entity.getDuracionFila());
    }

    public static JuegoEntity toEntity(DatosJuego datos){
        return new JuegoEntity(0, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.precioSolicitado());
    }
}
