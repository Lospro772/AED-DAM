package ies.puesto.talleres.repository;

import ies.puesto.talleres.model.DatosTaller;
import ies.puesto.talleres.model.Taller;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TallerJpaRepository implements ITallerRepository {

    private final TallerSpringDataRepository entidades;

    public TallerJpaRepository(TallerSpringDataRepository entidades) {
        this.entidades = entidades;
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
    public long crear(DatosTaller datos) {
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
