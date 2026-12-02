package ies.puesto.juegos.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import ies.puesto.juegos.repository.entity.JuegoEntity;

import javax.swing.tree.RowMapper;
import javax.swing.tree.TreePath;


public final class JuegoRowMapper {


    public JuegoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new JuegoEntity(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getInt("precio_centimos"),
                rs.getInt("min_jugadores"),
                rs.getInt("max_jugadores"),
                rs.getInt("duracion_minutos"));


    }


}
