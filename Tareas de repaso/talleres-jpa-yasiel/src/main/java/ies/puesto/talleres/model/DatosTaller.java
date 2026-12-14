package ies.puesto.talleres.model;

public record DatosTaller(
        String nombreSolicitado,
        String categoriaSolicitada,
        int precioSolicitado,
        int minParticipantesSolicitado,
        int maxParticipantesSolicitado,
        int duracionSolicitada) {
}
