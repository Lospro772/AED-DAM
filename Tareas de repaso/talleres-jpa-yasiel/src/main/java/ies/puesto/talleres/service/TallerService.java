package ies.puesto.talleres.service;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import ies.puesto.talleres.repository.ITallerRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TallerService implements ITallerService {

    private final ITallerRepository repository;

    public TallerService(ITallerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Taller> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Taller> buscarPorId(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Taller crear(DatosTaller datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Taller> actualizar(long id, DatosTaller datos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public boolean eliminar(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Taller> buscarPorNombre(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Taller> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Optional<Taller> buscarMasBaratoParaGrupo(int participantes, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
