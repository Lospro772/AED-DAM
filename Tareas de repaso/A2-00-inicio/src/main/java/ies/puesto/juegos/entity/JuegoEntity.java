package ies.puesto.juegos.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Tabla juegos: cada juego pertenece a una desarrolladora y tiene muchas reseñas. */
@Entity
@Table(name = "juegos")
public class JuegoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String titulo;

    @Column(nullable = false, length = 30)
    private String genero;

    @Column(nullable = false, precision = 7, scale = 2)
    private BigDecimal precio;

    /** Muchos juegos → una desarrolladora (columna desarrolladora_id). */
    @ManyToOne(optional = false)
    @JoinColumn(name = "desarrolladora_id", nullable = false)
    private DesarrolladoraEntity desarrolladora;

    /** Un juego → muchas reseñas. Al borrar el juego se borran sus reseñas. */
    @OneToMany(mappedBy = "juego", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ResenaEntity> resenas = new ArrayList<>();

    protected JuegoEntity() {
    }

    public JuegoEntity(String titulo, String genero, BigDecimal precio, DesarrolladoraEntity desarrolladora) {
        this.titulo = titulo;
        this.genero = genero;
        this.precio = precio;
        this.desarrolladora = desarrolladora;
    }

    /** Cambia los datos de un juego que ya existe. JPA guarda el cambio al terminar la transacción. */
    public void actualizar(String titulo, String genero, BigDecimal precio, DesarrolladoraEntity desarrolladora) {
        this.titulo = titulo;
        this.genero = genero;
        this.precio = precio;
        this.desarrolladora = desarrolladora;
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

    public DesarrolladoraEntity getDesarrolladora() {
        return desarrolladora;
    }
}
