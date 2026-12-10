package ies.puesto.juegos.controller;

import ies.puesto.juegos.api.JuegoRequest;
import ies.puesto.juegos.api.JuegoResponse;

import ies.puesto.juegos.mapper.JuegoApiMapper;
import ies.puesto.juegos.model.DatosJuego;
import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.service.IJuegoService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/juegos")
public class JuegoJdbcController {

    private final IJuegoService juegoService;

    public JuegoJdbcController(@Qualifier("juegoService") IJuegoService juegoService) {
        this.juegoService = juegoService;
    }

    @GetMapping
    public List<JuegoResponse> listar() {
        List<Juego> juegoList = juegoService.listar();
        List<JuegoResponse> juegoResponseList = new ArrayList<>();
        for (Juego juego:juegoList) {
            juegoResponseList.add(JuegoApiMapper.toApi(juego));
        }
        return juegoResponseList;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable("id") long id) {
        Optional<Juego> juegoOptional = juegoService.buscarPorId(id);
        if (juegoOptional.isEmpty()) {
            return ResponseEntity.of(Optional.empty());
        }
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juegoOptional.get());
        return ResponseEntity.of(Optional.of(juegoResponse));
    }

    @PostMapping
    public ResponseEntity<JuegoResponse> crear(@RequestBody JuegoRequest request) {
        /**
        if(false) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        **/
        DatosJuego juegoDatos = JuegoApiMapper.toDomain(request);
        Juego juego = juegoService.crear(juegoDatos);
        JuegoResponse juegoResponse = JuegoApiMapper.toApi(juego);
        return ResponseEntity.status(HttpStatus.CREATED).body(juegoResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable("id") long id,
            @RequestBody JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") long id) {
        boolean respuesta = juegoService.eliminar(id);
        if (!respuesta) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/busquedas/nombre")
    public List<JuegoResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        List<Juego> listJuevos = juegoService.buscarPorNombre(texto);
        return juegoService.buscarPorNombre(texto).stream().map(JuegoApiMapper::toApi).toList();
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<JuegoResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<?> buscarMasBaratoParaGrupo(
            @RequestParam("jugadores") int jugadores,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
