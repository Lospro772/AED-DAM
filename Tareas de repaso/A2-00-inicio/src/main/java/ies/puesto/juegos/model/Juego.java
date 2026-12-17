package ies.puesto.juegos.model;

import java.math.BigDecimal;

/**
 * Un juego de la plataforma. Es el modelo de dominio: no sabe nada de HTTP
 * ni de dónde se guarda. Sus campos son privados y no cambian.
 */
public class Juego {
    private final Long id;
    private final String titulo;
    private final String genero;
    private final BigDecimal precio;
    private final String desarrolladora;

    public Juego(Long id, String titulo, String genero, BigDecimal precio, String desarrolladora) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.precio = precio;
        this.desarrolladora = desarrolladora;
    }

    /** Copia del juego con el identificador que le asigna el almacenamiento. */
    public Juego conId(long nuevoId) {
        return new Juego(nuevoId, titulo, genero, precio, desarrolladora);
    }

    /** Un juego es nuevo mientras no tiene identificador. */
    public boolean esNuevo() {
        return id == null;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getDesarrolladora() {
        return desarrolladora;
    }
}
