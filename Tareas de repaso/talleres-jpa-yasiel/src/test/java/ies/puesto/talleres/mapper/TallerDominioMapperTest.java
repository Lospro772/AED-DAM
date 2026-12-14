package ies.puesto.talleres.mapper;

import org.junit.jupiter.api.Test;

import static ies.puesto.talleres.soporte.TalleresPrueba.comprobarCampos;
import static ies.puesto.talleres.soporte.TalleresPrueba.datosValidos;

class TallerDominioMapperTest {

    @Test
    void debeConstruirElTallerConElIdGenerado() {
        var taller = TallerDominioMapper.aTaller(84L, datosValidos());

        comprobarCampos(taller, 84L, datosValidos());
    }
}
