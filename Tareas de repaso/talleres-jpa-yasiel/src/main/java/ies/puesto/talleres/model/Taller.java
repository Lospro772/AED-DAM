package ies.puesto.talleres.model;

public class Taller {
    private final long identificador;
    private final String titulo;
    private final String categoriaCultural;
    private final int costeEnCentimos;
    private final int participantesMinimos;
    private final int participantesMaximos;
    private final int minutosDeSesion;

    public Taller(
            long identificador,
            String titulo,
            String categoriaCultural,
            int costeEnCentimos,
            int participantesMinimos,
            int participantesMaximos,
            int minutosDeSesion) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.categoriaCultural = categoriaCultural;
        this.costeEnCentimos = costeEnCentimos;
        this.participantesMinimos = participantesMinimos;
        this.participantesMaximos = participantesMaximos;
        this.minutosDeSesion = minutosDeSesion;
    }

    public long getIdentificador() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public String getTitulo() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public String getCategoriaCultural() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getCosteEnCentimos() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getParticipantesMinimos() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getParticipantesMaximos() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public int getMinutosDeSesion() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
