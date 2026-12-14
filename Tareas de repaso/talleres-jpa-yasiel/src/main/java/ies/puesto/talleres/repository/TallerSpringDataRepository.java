package ies.puesto.talleres.repository;

import ies.puesto.talleres.entity.TallerEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


/**
 * Nota: Construye las query para cada una de las operaciones de busqueda especificas
 * TallerSpringDataRepository
 */

public interface TallerSpringDataRepository extends JpaRepository<TallerEntity, Long> {

    default List<TallerEntity> buscarPorNombreLiteral(String texto) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    default List<TallerEntity> buscarPorCategoriaYDuracion(String categoria, int maxMinutos) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    default List<TallerEntity> buscarCandidatosParaGrupo(int participantes, int maxMinutos, Pageable pagina) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    default int eliminarPorId(long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
