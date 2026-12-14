package ies.puesto.talleres.mapper;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
import org.junit.jupiter.api.Test;

import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;
import static ies.puesto.talleres.soporte.TalleresPrueba.tallerValido;
import static org.assertj.core.api.Assertions.assertThat;

class TallerApiMapperTest {

    @Test
    void debeConvertirLosSeisCamposDeLaPeticion() {
        var request = new TallerRequest("Cianotipia de barrio", "Fotografía", 2375, 2, 7, 43);

        assertThat(TallerApiMapper.toDomain(request)).isEqualTo(datosValidos());
    }

    @Test
    void debeConservarLosSieteCamposEnLaRespuesta() {
        var esperado = new TallerResponse(84L, "Cianotipia de barrio", "Fotografía", 2375, 2, 7, 43);

        assertThat(TallerApiMapper.toApi(tallerValido(84L))).isEqualTo(esperado);
    }
}
