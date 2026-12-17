package ies.puesto.juegos.repository.jpa; 

import ies.puesto.juegos.entity.ResenaEntity;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data: acceso a la tabla resenas. */
public interface ResenaSpringDataRepository extends JpaRepository<ResenaEntity, Long> {

    List<ResenaEntity> findByJuegoIdOrderByIdAsc(Long juegoId);

    Optional<ResenaEntity> findByIdAndJuegoId(Long id, Long juegoId);
}
