package ies.puesto.juegos.repository.jpa; 

import ies.puesto.juegos.entity.JuegoEntity;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data: acceso a la tabla juegos. */
public interface JuegoSpringDataRepository extends JpaRepository<JuegoEntity, Long> {

    List<JuegoEntity> findAllByOrderByIdAsc();
}
