package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import java.util.List;
import java.util.Optional;

public interface JuegoRepository {
    List<Juego> listar();
    Optional<Juego> buscarPorId(long id);
    Juego crear(NuevoJuego juego);
    boolean actualizar(Juego juego);
    boolean eliminar(long id);
    List<Juego> buscarPorNombre(String texto);
    List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos);
    List<Juego> buscarParaGrupo(int jugadores);
    Optional<Juego> buscarMasCortoDeCategoria(String categoria);
    List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo);
}
