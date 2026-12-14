package ies.puesto.talleres.controller;

import ies.puesto.talleres.api.TallerRequest;
import ies.puesto.talleres.api.TallerResponse;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/talleres")
public class TallerJpaController {

   
    @GetMapping
    public List<TallerResponse> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerResponse> buscarPorId(@PathVariable("id") long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PostMapping
    public ResponseEntity<TallerResponse> crear(@RequestBody TallerRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerResponse> actualizar(
            @PathVariable("id") long id,
            @RequestBody TallerRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TallerResponse> eliminar(@PathVariable("id") long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/nombre")
    public List<TallerResponse> buscarPorNombre(@RequestParam("texto") String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/categoria-y-duracion")
    public List<TallerResponse> buscarPorCategoriaYDuracion(
            @RequestParam("categoria") String categoria,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/mas-barato-para-grupo")
    public ResponseEntity<TallerResponse> buscarMasBaratoParaGrupo(
            @RequestParam("participantes") int participantes,
            @RequestParam("maxMinutos") int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
