package ies.puesto.juegos.model;

public record DatosJuego(
        String nombreSolicitado,
        String categoriaSolicitada,
        int precioSolicitado,
        int minJugadoresSolicitado,
        int maxJugadoresSolicitado,
        int duracionSolicitada) {
}
