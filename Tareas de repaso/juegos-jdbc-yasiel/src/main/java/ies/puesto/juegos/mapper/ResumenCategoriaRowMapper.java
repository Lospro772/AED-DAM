package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.ResumenCategoria;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class ResumenCategoriaRowMapper{
    public ResumenCategoria mapRow(ResultSet rs, int numRow) throws SQLException {

        return new ResumenCategoria(
                rs.getString("categoria"),
                rs.getLong("total_juegos"));
    }
}
