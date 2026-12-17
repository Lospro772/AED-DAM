package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.Juego;
import java.math.BigDecimal;
import org.apache.commons.csv.CSVRecord;

/** Traduce entre un registro del CSV y un Juego. Columnas: id,titulo,genero,precio,desarrolladora */
public final class JuegoCsvMapper {
    public static final String[] CABECERA = {"id", "titulo", "genero", "precio", "desarrolladora"};

    private JuegoCsvMapper() {
        // Solo métodos static: no se crean objetos de esta clase
    }

    /** Registro del CSV → Juego. Las columnas se leen por su nombre de la cabecera. */
    public static Juego desdeRegistro(CSVRecord registro) {
        return new Juego(
                Long.parseLong(registro.get("id")),
                registro.get("titulo"),
                registro.get("genero"),
                new BigDecimal(registro.get("precio")),
                registro.get("desarrolladora"));
    }

    /** Juego → valores de una fila, en el mismo orden que la cabecera. */
    public static Object[] aValores(Juego juego) {
        return new Object[] {
                juego.getId(),
                juego.getTitulo(),
                juego.getGenero(),
                juego.getPrecio().toPlainString(),
                juego.getDesarrolladora()
        };
    }
}
