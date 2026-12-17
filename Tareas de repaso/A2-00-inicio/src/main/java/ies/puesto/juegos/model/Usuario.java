package ies.puesto.juegos.model;

/** Un usuario de PIXEL PLAY. Se guarda el hash de la clave, nunca la clave. El rol es JUGADOR o ADMIN. */
public record Usuario(String nombre, String claveHash, String rol) {
}