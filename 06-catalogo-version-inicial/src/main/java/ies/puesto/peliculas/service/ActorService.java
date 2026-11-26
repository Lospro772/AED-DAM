package ies.puesto.peliculas.service;

import ies.puesto.peliculas.repository.IActorRepository;
import ies.puesto.peliculas.model.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ActorService {
    private final IActorRepository repositorio;

    public ActorService(IActorRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Actor> listar() {
        return repositorio.buscarTodos();
    }

    public Actor obtener(String idActor) {
        return repositorio.obtener(idActor);
    }
}
