package ies.puesto.juegos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Tabla resenas: cada reseña pertenece a un juego (columna juego_id). */
@Entity
@Table(name = "resenas")
public class ResenaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "juego_id", nullable = false)
    private JuegoEntity juego;

    @Column(nullable = false, length = 40)
    private String autor;

    @Column(nullable = false)
    private int puntuacion;

    @Column(length = 280)
    private String comentario;

    protected ResenaEntity() {
    }

    public ResenaEntity(JuegoEntity juego, String autor, int puntuacion, String comentario) {
        this.juego = juego;
        this.autor = autor;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public JuegoEntity getJuego() {
        return juego;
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
