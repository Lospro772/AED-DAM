package ies.puesto.juegos.repository;

import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.mapper.ResumenCategoriaRowMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.model.NuevoJuego;
import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Optional;

public class JuegoJdbcRepository implements JuegoRepository {

    private static final String SELECT = "SELECT id, nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos " +
            "FROM Juego WHERE id = ?";

    private static final String INSERTAR = "INSERT INTO juegos  (nombre, categoria, precio_centimos, min_jugadores, max_jugadores, duracion_minutos)" +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE juegos SET nombre = ?, categoria = ?, precio_centimos = ?, min_jugadores = ?," +
            " max_jugadores = ?, duracion_minutos = ? WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM juegos WHERE id = ?";

    private final JdbcTemplate jdbc;
    private final JuegoRowMapper juegoRowMapper = new JuegoRowMapper();
    private final ResumenCategoriaRowMapper ResumenCategoriaRowMapper = new ResumenCategoriaRowMapper();

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Juego> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Juego crear(NuevoJuego juego) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean actualizar(Juego juego) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarPorPrecioYDuracion(int desde, int hasta, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Juego> buscarParaGrupo(int jugadores) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Juego> buscarMasCortoDeCategoria(String categoria) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<ResumenCategoria> buscarCategoriasConMinimoDeJuegos(int minimo) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
