package ies.puesto.talleres.mapper;

import ies.puesto.talleres.entity.TallerEntity;
import ies.puesto.talleres.model.DatosTaller;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static ies.puesto.talleres.soporte.TalleresPrueba.comprobarCampos;
import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;
import static org.assertj.core.api.Assertions.assertThat;

class TallerEntityMapperTest {

    @Test
    void debeCrearUnaEntidadConLosSeisCamposYSinId() {
        var entidad = TallerEntityMapper.toEntity(datosValidos());

        assertThat(entidad.getId()).isNull();
        assertThat(entidad.getNombre()).isEqualTo("Cianotipia de barrio");
        assertThat(entidad.getCategoria()).isEqualTo("Fotografía");
        assertThat(entidad.getPrecioCentimos()).isEqualTo(2375);
        assertThat(entidad.getMinParticipantes()).isEqualTo(2);
        assertThat(entidad.getMaxParticipantes()).isEqualTo(7);
        assertThat(entidad.getDuracionMinutos()).isEqualTo(43);
    }

    @Test
    void debeConservarLosSieteCamposAlConvertirAPojoDeDominio() {
        var entidad = new TallerEntity("Cianotipia de barrio", "Fotografía", 2375, 2, 7, 43);
        ReflectionTestUtils.setField(entidad, "id", 84L);

        comprobarCampos(TallerEntityMapper.toDomain(entidad), 84L, datosValidos());
    }

    @Test
    void debeActualizarLosSeisCamposSinTocarElId() {
        var entidad = new TallerEntity("Papel japonés", "Encuadernación", 830, 1, 4, 25);
        ReflectionTestUtils.setField(entidad, "id", 84L);
        DatosTaller datosNuevos = datosValidos();

        TallerEntityMapper.actualizarEntidad(entidad, datosNuevos);

        comprobarCampos(TallerEntityMapper.toDomain(entidad), 84L, datosNuevos);
    }
}
