package ies.puesto.juegos.pruebas;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties = "spring.datasource.url=jdbc:sqlite::memory:")
@AutoConfigureMockMvc
@ActiveProfiles("memoria")
class EtapaSeguridadTest {
    @Autowired MockMvc mvc;
    @Test void catalogoSinCredenciales() throws Exception {
        mvc.perform(get("/api/juegos").accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }
}
