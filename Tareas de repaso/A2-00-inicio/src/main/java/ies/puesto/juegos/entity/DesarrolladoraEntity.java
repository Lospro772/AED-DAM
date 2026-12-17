package ies.puesto.juegos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Tabla desarrolladoras: cada estudio aparece una sola vez. */
@Entity
@Table(name = "desarrolladoras")
public class DesarrolladoraEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 60)
    private String nombre;

    protected DesarrolladoraEntity() {
        // JPA necesita un constructor sin parámetros
    }

    public DesarrolladoraEntity(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
