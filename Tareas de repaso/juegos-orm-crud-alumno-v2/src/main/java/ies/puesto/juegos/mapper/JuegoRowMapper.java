package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class JuegoRowMapper implements RowMapper<JuegoEntity> {

    @Override
    public JuegoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new JuegoEntity(
                rs.getLong("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getInt("precio_centimos"),
                rs.getInt("min_jugadores"),
                rs.getInt("max_jugadores"),
                rs.getInt("duracion_minutos")
        );
    }
}
