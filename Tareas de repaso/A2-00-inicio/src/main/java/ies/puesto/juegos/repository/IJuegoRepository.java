package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Juego;

/**
 * Lo que el servicio necesita para guardar juegos, sin decir dónde.
 * Hay cinco implementaciones (CSV, JSON, XML, JDBC y JPA) y el perfil activo elige una.
 */
public interface IJuegoRepository extends IRepository<Juego, Long> {
}
