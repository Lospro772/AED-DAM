package ies.puesto.juegos.mapper; 

import ies.puesto.juegos.entity.DesarrolladoraEntity;
import ies.puesto.juegos.entity.JuegoEntity;

import ies.puesto.juegos.model.Juego;

/** Traduce entre JuegoEntity (tablas) y Juego (dominio). La desarrolladora pasa de texto a entidad y al revés. */
public final class JuegoEntityMapper {

    private JuegoEntityMapper() {
    }

    public static Juego aDominio(JuegoEntity entidad) {
        return new Juego(
                entidad.getId(),
                entidad.getTitulo(),
                entidad.getGenero(),
                entidad.getPrecio(),
                entidad.getDesarrolladora().getNombre());
    }

    public static JuegoEntity aEntidadNueva(Juego juego, DesarrolladoraEntity desarrolladora) {
        return new JuegoEntity(juego.getTitulo(), juego.getGenero(), juego.getPrecio(), desarrolladora);
    }

    public static void copiarEnEntidad(Juego juego, DesarrolladoraEntity desarrolladora, JuegoEntity destino) {
        destino.actualizar(juego.getTitulo(), juego.getGenero(), juego.getPrecio(), desarrolladora);
    }
}
