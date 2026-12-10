package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.mapper.JuegoEntityMapper;
import ies.puesto.juegos.mapper.JuegoRowMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository("juegoJdbcRepository")
public class JuegoJdbcRepository implements IJuegoRepository {

    private final JdbcTemplate jdbc;

    private final JuegoRowMapper rowMapper;

    public JuegoJdbcRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.rowMapper = new JuegoRowMapper();
    }


    /*
        id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL CHECK (length(trim(nombre)) BETWEEN 1 AND 120),
    categoria TEXT NOT NULL CHECK (length(trim(categoria)) BETWEEN 1 AND 60),
    precio_centimos INTEGER NOT NULL CHECK (precio_centimos BETWEEN 0 AND 1000000),
    min_jugadores INTEGER NOT NULL CHECK (min_jugadores BETWEEN 1 AND 20),
    max_jugadores INTEGER NOT NULL CHECK (max_jugadores BETWEEN min_jugadores AND 20),
    duracion_minutos INTEGER NOT NULL CHECK (duracion_minutos BETWEEN 1 AND 600)
     */


    @Override
    public List<Juego> listar() {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores," +
                "max_jugadores, duracion_minutos from juegos ORDER BY id ASC";


        return jdbc.query(sql, rowMapper).stream().map(JuegoEntityMapper::toDomain).toList();

        /**
         * List<JuegoEntity> listEntity = jdbc.query(sql, rowMapper).stream().toList();
        List<Juego> lista = new ArrayList<>();
        for (JuegoEntity entity:listEntity) {
            lista.add(JuegoEntityMapper.toDomain(entity));
        }

        return  lista;
         **/
    }

    @Override
    public Optional<Juego> buscarPorId(long id) {
        String sql = "select id, nombre, categoria, precio_centimos, min_jugadores," +
                "max_jugadores, duracion_minutos from juegos where id=?";

        return jdbc.query(sql, rowMapper,id).stream().map(JuegoEntityMapper::toDomain).findFirst();
        /**
        List<Juego> listJuego = listar();
        for (Juego juego:listJuego) {
            if (juego.getIdentificador() == id) {
                return Optional.of(juego);
            }
        }
        return Optional.empty();
         **/
    }

    @Override
    public long crear(DatosJuego datos) {
        String sql = "insert into juegos(nombre, categoria, precio_centimos, min_jugadores, "+
                "max_jugadores, duracion_minutos) values (?,?,?,?,?,?) RETURNING id";

        Long id = jdbc.queryForObject(sql, Long.class, datos.nombreSolicitado(), datos.categoriaSolicitada(),
                datos.precioSolicitado(), datos.minJugadoresSolicitado(), datos.maxJugadoresSolicitado(), datos.duracionSolicitada());

       return id;
    }

    @Override
    public Optional<Juego> actualizar(long id, DatosJuego datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean eliminar(long id) {
        String sql = "delete from juegos where id= ?";
        /**
        int valor = jdbc.update(sql, id);
        if (valor == 0) {
            return false;
        }
        return true;
         **/
        return jdbc.update(sql,id) == 1;

    }

    @Override
    public List<Juego> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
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
