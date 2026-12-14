package ies.puesto.talleres;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.file.Path;

import static ies.puesto.talleres.soporte.TalleresPrueba.prepararBase;
import static ies.puesto.talleres.soporte.TalleresPrueba.urlSqlite;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TalleresApiTest {

    private static final String API = "/api/v1/talleres";

    @TempDir
    static Path directorio;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    @Autowired
    private JdbcTemplate jdbc;

    @DynamicPropertySource
    static void configurarBaseDePruebas(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", TalleresApiTest::urlDePruebas);
    }

    @BeforeEach
    void restaurarDatos() {
        prepararBase(urlDePruebas());
    }

    @Test
    void debeCompletarElCicloCrudConElMismoId() throws Exception {
        ObjectNode alta = json.createObjectNode().put("nombre", "Cianotipia de barrio").put("categoria", "Fotografía")
                .put("precioCentimos", 2375).put("minParticipantes", 2)
                .put("maxParticipantes", 7).put("duracionMinutos", 43);
        var respuestaAlta = mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(alta.toString()))
                .andExpect(status().isCreated()).andReturn().getResponse();

        var creado = json.readTree(respuestaAlta.getContentAsByteArray());
        long id = creado.path("id").asLong();
        assertThat(id).isGreaterThan(10L);
        assertThat(creado).isEqualTo(json.readTree(alta.deepCopy().put("id", id).toString()));
        assertThat(jdbc.queryForObject("SELECT nombre FROM talleres WHERE id = ?", String.class, id))
                .isEqualTo("Cianotipia de barrio");
        String ruta = API + "/" + id;
        var consultaAlta = mvc.perform(get(ruta)).andExpect(status().isOk()).andReturn().getResponse();
        assertThat(json.readTree(consultaAlta.getContentAsByteArray())).isEqualTo(creado);

        ObjectNode cambio = json.createObjectNode().put("nombre", "Cianotipia al sol").put("categoria", "Cerámica")
                .put("precioCentimos", 3250).put("minParticipantes", 3)
                .put("maxParticipantes", 8).put("duracionMinutos", 55);
        var respuestaCambio = mvc.perform(put(ruta).contentType(MediaType.APPLICATION_JSON)
                        .content(cambio.toString()))
                .andExpect(status().isOk()).andReturn().getResponse();

        var actualizado = json.readTree(respuestaCambio.getContentAsByteArray());
        assertThat(actualizado).isEqualTo(json.readTree(cambio.deepCopy().put("id", id).toString()));
        var consultaCambio = mvc.perform(get(ruta)).andExpect(status().isOk()).andReturn().getResponse();
        assertThat(json.readTree(consultaCambio.getContentAsByteArray())).isEqualTo(actualizado);
        assertThat(jdbc.queryForObject("SELECT duracion_minutos FROM talleres WHERE id = ?", Integer.class, id))
                .isEqualTo(55);

        mvc.perform(delete(ruta)).andExpect(status().isNoContent()).andExpect(content().string(""));
        mvc.perform(get(ruta)).andExpect(status().isNotFound());
        assertThat(jdbc.queryForList("SELECT id FROM talleres WHERE id = ?", id)).isEmpty();
    }

    @Test
    void debeConservarLaBaseAlRechazarEntradasInvalidas() throws Exception {
        var antes = jdbc.queryForList("SELECT * FROM talleres ORDER BY id");
        var invalido = json.createObjectNode().put("nombre", "Cianotipia de barrio").put("categoria", "Fotografía")
                .put("precioCentimos", 2375).put("minParticipantes", 8)
                .put("maxParticipantes", 7).put("duracionMinutos", 43);

        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                .content(invalido.toString())).andExpect(status().isBadRequest());
        mvc.perform(put(API + "/3").contentType(MediaType.APPLICATION_JSON)
                .content(invalido.toString())).andExpect(status().isBadRequest());

        assertThat(jdbc.queryForList("SELECT * FROM talleres ORDER BY id")).isEqualTo(antes);
    }

    private static String urlDePruebas() {
        return urlSqlite(directorio.resolve("api.sqlite3"));
    }
}
