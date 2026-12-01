package ies.puesto.juegos.controller;

import ies.puesto.juegos.controller.api.JuegoRequest;
import ies.puesto.juegos.controller.api.JuegoResponse;
import ies.puesto.juegos.controller.api.ResumenCategoriaResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

public class JuegoJdbcController {

    public List<JuegoResponse> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> buscarPorId(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<JuegoResponse> crear(JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> actualizar(long id,JuegoRequest request) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public List<JuegoResponse> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public List<JuegoResponse> buscarPorPrecioYDuracion(int desde,int hasta,int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

  
    public List<JuegoResponse> buscarParaGrupo(int jugadores) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }


    public ResponseEntity<?> buscarMasCortoDeCategoria(String categoria) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @GetMapping("/busquedas/resumen-categorias")
    public List<ResumenCategoriaResponse> buscarCategoriasConMinimoDeJuegos(int minimo) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
