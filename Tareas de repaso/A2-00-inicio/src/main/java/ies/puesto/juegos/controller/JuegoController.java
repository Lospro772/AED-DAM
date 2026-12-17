package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;
import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.JuegoService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Traduce HTTP: recibe DTO, llama al servicio con objetos de dominio y devuelve DTO.
 * Valida la entrada: el cuerpo con @Valid y los parámetros de ruta con @Positive.
 * Desde Spring 6.1 no hace falta @Validated: un id negativo responde 400 por sí solo.
 */
@Tag(name = "2. Juegos")
@RestController
@RequestMapping("/api/juegos")
public class JuegoController {
    private final JuegoService servicio;

    public JuegoController(JuegoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<JuegoResponse> listar() {
        return JuegoApiMapper.aRespuestas(servicio.listar());
    }

    @GetMapping("/{id}")
    public JuegoResponse buscar(@PathVariable("id") @Positive long id) {
        return JuegoApiMapper.aRespuesta(servicio.buscar(id));
    }

    @PostMapping
    public ResponseEntity<JuegoResponse> crear(@Valid @RequestBody JuegoRequest peticion) {
        Juego creado = servicio.crear(JuegoApiMapper.aDominio(peticion));
        URI ubicacion = URI.create("/api/juegos/" + creado.getId());
        return ResponseEntity.created(ubicacion).body(JuegoApiMapper.aRespuesta(creado));
    }

    @PutMapping("/{id}")
    public JuegoResponse actualizar(@PathVariable("id") @Positive long id, @Valid @RequestBody JuegoRequest peticion) {
        Juego actualizado = servicio.actualizar(id, JuegoApiMapper.aDominio(peticion));
        return JuegoApiMapper.aRespuesta(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") @Positive long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
