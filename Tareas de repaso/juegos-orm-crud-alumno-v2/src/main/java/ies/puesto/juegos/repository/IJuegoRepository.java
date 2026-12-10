package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;

import java.util.List;
import java.util.Optional;

public interface IJuegoRepository {

    List<Juego> listar();

    Optional<Juego> buscarPorId(long id);

    long crear(DatosJuego datos);

    Optional<Juego> actualizar(long id, DatosJuego datos);

    boolean eliminar(long id);

    List<Juego> buscarPorNombre(String texto);

    List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos);

    Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos);
}
