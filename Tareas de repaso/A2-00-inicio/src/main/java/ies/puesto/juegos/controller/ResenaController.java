package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.ResenaRequest;
import ies.puesto.juegos.api.ResenaResponse;
import ies.puesto.juegos.mapper.ResenaApiMapper;
import ies.puesto.juegos.model.Resena;
import ies.puesto.juegos.service.ResenaService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Reseñas de un juego. Solo existe con el perfil jpa, porque necesita tablas relacionadas. */
@Tag(name = "3. Reseñas")
@RestController
@Profile("jpa")
@RequestMapping("/api/juegos/{juegoId}/resenas")
public class ResenaController {
    private final ResenaService servicio;

    public ResenaController(ResenaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<ResenaResponse> listar(@PathVariable("juegoId") @Positive long juegoId) {
        return ResenaApiMapper.aRespuestas(servicio.listar(juegoId));
    }

    @GetMapping("/{resenaId}")
    public ResenaResponse buscar(@PathVariable("juegoId") @Positive long juegoId,
                                 @PathVariable("resenaId") @Positive long resenaId) {
        return ResenaApiMapper.aRespuesta(servicio.buscar(juegoId, resenaId));
    }

    @PostMapping
    public ResponseEntity<ResenaResponse> escribir(@PathVariable("juegoId") @Positive long juegoId,
                                                   @Valid @RequestBody ResenaRequest peticion) {
        Resena creada = servicio.escribir(ResenaApiMapper.aDominio(juegoId, peticion.autor(), peticion));
        URI ubicacion = URI.create("/api/juegos/" + juegoId + "/resenas/" + creada.getId());
        return ResponseEntity.created(ubicacion).body(ResenaApiMapper.aRespuesta(creada));
    }
}
