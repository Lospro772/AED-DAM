package ies.puesto.juegos.repository;

import ies.puesto.juegos.entity.JuegoEntityOrm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IJuegoJpaSpringRepository extends JpaRepository<JuegoEntityOrm, Long> {
    List<JuegoEntityOrm> findByNombreFila(String nombre);

    /**
     * @Query("SELECT j FROM JuegoEntityOrm j WHERE j.nombreFila = :nombre")
     * List<JuegoEntityOrm> findByNombre(@Param("nombre") String nombre);
     */
}
