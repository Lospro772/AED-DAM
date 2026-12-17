package ies.puesto.juegos.mapper;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.model.Juego;
import java.util.List;

/**
 * Traduce entre los DTO de la API y el modelo de dominio.
 * Solo tiene métodos static: no guarda estado y no hace falta crear objetos.
 */
public final class JuegoApiMapper {

    private JuegoApiMapper() {
        // Constructor privado: nadie puede hacer new JuegoApiMapper()
    }

    /** JuegoRequest → Juego nuevo (todavía sin id). */
    public static Juego aDominio(JuegoRequest peticion) {
        return new Juego(null,
                peticion.titulo().strip(),
                peticion.genero().strip(),
                peticion.precio(),
                peticion.desarrolladora().strip());
    }

    /** Juego → JuegoResponse. */
    public static JuegoResponse aRespuesta(Juego juego) {
        return new JuegoResponse(
                juego.getId(),
                juego.getTitulo(),
                juego.getGenero(),
                juego.getPrecio(),
                juego.getDesarrolladora());
    }

    /** Lista de juegos → lista de respuestas, aplicando aRespuesta a cada uno. */
    public static List<JuegoResponse> aRespuestas(List<Juego> juegos) {
        return juegos.stream().map(JuegoApiMapper::aRespuesta).toList();
    }
}
