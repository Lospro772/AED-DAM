package ies.puesto.juegos.service;

import ies.puesto.juegos.mapper.JuegoDominioMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("juegoService")
public class JuegoService implements IJuegoService {
    private final IJuegoRepository juegoJdbcRepository;

    public JuegoService(@Qualifier("juegoJpaRepository") IJuegoRepository juegoJdbcRepository) {
        this.juegoJdbcRepository = juegoJdbcRepository;
    }
    //@Repository("juegoJdbcRepository")

    @Override
    public List<Juego> listar() {
       return juegoJdbcRepository.listar();
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        return juegoJdbcRepository.buscarPorId(id);
    }

    @Override
    public Juego crear(DatosJuego datos) {
        long id = juegoJdbcRepository.crear(datos);
        Juego juego = JuegoDominioMapper.aJuego(id, datos);
        return juego;
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean eliminar(long id) {
        return juegoJdbcRepository.eliminar(id);
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        List<Juego> list = juegoJdbcRepository.buscarPorNombre(texto);
        return list;
    }

    @Override
    public List<Juego> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarMasBaratoParaGrupo(int jugadores, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
