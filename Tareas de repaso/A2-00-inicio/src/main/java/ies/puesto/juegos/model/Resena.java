package ies.puesto.juegos.model;

/** Una reseña que un jugador escribe sobre un juego. Solo existe con JPA. */
public class Resena {
    private final Long id;
    private final long juegoId;
    private final String autor;
    private final int puntuacion;
    private final String comentario;

    public Resena(Long id, long juegoId, String autor, int puntuacion, String comentario) {
        this.id = id;
        this.juegoId = juegoId;
        this.autor = autor;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public long getJuegoId() {
        return juegoId;
    }

    public String getAutor() {
        return autor;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public String getComentario() {
        return comentario;
    }
}
