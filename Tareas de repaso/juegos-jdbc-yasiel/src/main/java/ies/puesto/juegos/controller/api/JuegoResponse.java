package ies.puesto.juegos.controller.api;

public record JuegoResponse(
        long id,
        String nombre,
        String categoria,
        int precioCentimos,
        int minJugadores,
        int maxJugadores,
        int duracionMinutos) {
}
