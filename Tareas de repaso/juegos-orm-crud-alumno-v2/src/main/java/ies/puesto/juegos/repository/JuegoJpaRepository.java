package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import ies.puesto.juegos.mapper.JuegoEntityOrmMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("juegoJpaRepository")
public class JuegoJpaRepository implements IJuegoRepository {


    @Override
    public List<Juego> listar() {
        return List.of();
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        return Optional.empty();
    }

    @Override
    public long crear(DatosJuego datos) {
        return 0;
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        return Optional.empty();
    }

    @Override
    public boolean eliminar(long id) {
        return false;
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        return List.of();
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        return List.of();
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        return Optional.empty();
    }
}
