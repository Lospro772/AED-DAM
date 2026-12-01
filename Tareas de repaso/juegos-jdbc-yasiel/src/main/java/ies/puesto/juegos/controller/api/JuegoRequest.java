package ies.puesto.juegos.controller.api;

public record JuegoRequest(
        String nombre,
        String categoria,
        Integer precioCentimos,
        Integer minJugadores,
        Integer maxJugadores,
        Integer duracionMinutos) {
}
