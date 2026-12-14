package ies.puesto.talleres.mapper;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;

public final class TallerApiMapper {
    private TallerApiMapper() {
    }

    public static DatosTaller toDomain(TallerRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    public static TallerResponse toApi(Taller taller) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
