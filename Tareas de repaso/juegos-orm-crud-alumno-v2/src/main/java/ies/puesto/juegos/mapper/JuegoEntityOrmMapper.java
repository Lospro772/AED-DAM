package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

public final class JuegoEntityOrmMapper {
    private JuegoEntityOrmMapper() {
    }

    public static Juego toDomain(JuegoEntityOrm entity) {
        return new Juego(entity.getIdFila(), entity.getNombreFila(), entity.getCategoriaFila(), entity.getPrecioFila(), entity.getMinJugadoresFila(), entity.getMaxJugadoresFila(), entity.getDuracionFila());
    }

    public static JuegoEntityOrm toEntity(DatosJuego datos){
        return new JuegoEntityOrm(0, datos.nombreSolicitado(), datos.categoriaSolicitada(), datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.precioSolicitado());
    }
}
