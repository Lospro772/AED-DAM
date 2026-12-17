package ies.puesto.juegos.repository.fichero;

import java.math.BigDecimal;

/**
 * Cómo se escribe un juego en los ficheros JSON y XML. Es un record, como Producto en la ruta de ficheros,
 * y Jackson lo lee y lo escribe sin anotaciones. El modelo Juego no sabe nada de Jackson.
 */
public record JuegoArchivo(long id, String titulo, String genero, BigDecimal precio, String desarrolladora) {
}
