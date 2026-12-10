package ies.puesto.juegos.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "juegos")
public class JuegoEntityOrm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idFila;

    @Column(name = "nombre")
    private String nombreFila;

    @Column(name = "categoria")
    private String categoriaFila;

    @Column(name = "precio_centimos")
    private int precioFila;

    @Column(name = "min_jugadores")
    private int minJugadoresFila;

    @Column(name = "max_jugadores")
    private int maxJugadoresFila;

    @Column(name = "duracion_minutos")
    private int duracionFila;

    protected JuegoEntityOrm() {}

    public JuegoEntityOrm(
            long idFila,
            String nombreFila,
            String categoriaFila,
            int precioFila,
            int minJugadoresFila,
            int maxJugadoresFila,
            int duracionFila) {
        this.idFila = idFila;
        this.nombreFila = nombreFila;
        this.categoriaFila = categoriaFila;
        this.precioFila = precioFila;
        this.minJugadoresFila = minJugadoresFila;
        this.maxJugadoresFila = maxJugadoresFila;
        this.duracionFila = duracionFila;
    }

    public long getIdFila() {
        return idFila;
    }

    public String getNombreFila() {
        return nombreFila;
    }

    public String getCategoriaFila() {
        return categoriaFila;
    }

    public int getPrecioFila() {
        return precioFila;
    }

    public int getMinJugadoresFila() {
        return minJugadoresFila;
    }

    public int getMaxJugadoresFila() {
        return maxJugadoresFila;
    }

    public int getDuracionFila() {
        return duracionFila;
    }
}
