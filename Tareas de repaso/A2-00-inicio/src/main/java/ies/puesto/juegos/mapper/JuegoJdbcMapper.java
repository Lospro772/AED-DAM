package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.Juego;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Traduce una fila de la tabla juegos_jdbc a un Juego. Se usa como RowMapper: JuegoJdbcMapper::desdeFila */
public final class JuegoJdbcMapper {

    private JuegoJdbcMapper() {
    }

    public static Juego desdeFila(ResultSet fila, int numeroFila) throws SQLException {
        return new Juego(
                fila.getLong("id"),
                fila.getString("titulo"),
                fila.getString("genero"),
                fila.getBigDecimal("precio"),
                fila.getString("desarrolladora"));
    }
}
