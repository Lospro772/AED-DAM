package ies.puesto.juegos.model;

public record NuevoJuego(
        String titulo,
        String genero,
        int costeEnCentimos,
        int jugadoresMinimos,
        int jugadoresMaximos,
        int minutosDePartida) {
}
