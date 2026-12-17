package ies.puesto.juegos.repository.jpa; 

import ies.puesto.juegos.entity.DesarrolladoraEntity;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data genera la implementación. findByNombre se deduce del nombre del método. */
public interface DesarrolladoraSpringDataRepository extends JpaRepository<DesarrolladoraEntity, Long> {

    Optional<DesarrolladoraEntity> findByNombre(String nombre);
}
