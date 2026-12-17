package ies.puesto.juegos.repository.jdbc; 

import ies.puesto.juegos.mapper.JuegoJdbcMapper;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Juegos en la tabla juegos_jdbc, con SQL escrito a mano y JdbcClient. */
@Repository
@Profile("jdbc")
public class JuegoJdbcRepository implements IJuegoRepository {
    private static final String COLUMNAS = "id, titulo, genero, precio, desarrolladora";
    private final JdbcClient jdbc;

    public JuegoJdbcRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Juego> findAll() {
        return jdbc.sql("SELECT " + COLUMNAS + " FROM juegos_jdbc ORDER BY id")
                .query(JuegoJdbcMapper::desdeFila)
                .list();
    }

    @Override
    public Optional<Juego> findById(Long id) {
        return jdbc.sql("SELECT " + COLUMNAS + " FROM juegos_jdbc WHERE id = ?")
                .param(id)
                .query(JuegoJdbcMapper::desdeFila)
                .optional();
    }

    @Override
    public Juego create(Juego juego) {
        return jdbc.sql("INSERT INTO juegos_jdbc (titulo, genero, precio, desarrolladora) "
                        + "VALUES (?, ?, ?, ?) RETURNING " + COLUMNAS)
                .params(juego.getTitulo(), juego.getGenero(), juego.getPrecio(), juego.getDesarrolladora())
                .query(JuegoJdbcMapper::desdeFila)
                .single();
    }

    @Override
    public boolean update(Juego juego) {
        int filas = jdbc.sql("UPDATE juegos_jdbc SET titulo = ?, genero = ?, precio = ?, desarrolladora = ? WHERE id = ?")
                .params(juego.getTitulo(), juego.getGenero(), juego.getPrecio(), juego.getDesarrolladora(), juego.getId())
                .update();
        return filas > 0;
    }

    @Override
    public boolean delete(Long id) {
        return jdbc.sql("DELETE FROM juegos_jdbc WHERE id = ?").param(id).update() > 0;
    }
}
