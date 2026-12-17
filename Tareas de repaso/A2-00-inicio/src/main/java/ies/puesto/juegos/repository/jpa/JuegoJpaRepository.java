package ies.puesto.juegos.repository.jpa; 

import ies.puesto.juegos.entity.DesarrolladoraEntity;
import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.mapper.JuegoEntityMapper;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa nuestra interfaz IJuegoRepository con los repositorios de Spring Data (*EntityRepository).
 * La desarrolladora se busca por nombre y, si no existe, se crea en su propia tabla.
 */
@Repository
@Profile("jpa")
@Transactional
public class JuegoJpaRepository implements IJuegoRepository {
    private final JuegoSpringDataRepository juegos;
    private final DesarrolladoraSpringDataRepository desarrolladoras;

    public JuegoJpaRepository(JuegoSpringDataRepository juegos, DesarrolladoraSpringDataRepository desarrolladoras) {
        this.juegos = juegos;
        this.desarrolladoras = desarrolladoras;
    }

    @Override
    public List<Juego> findAll() {
        return juegos.findAllByOrderByIdAsc().stream().map(JuegoEntityMapper::aDominio).toList();
    }

    @Override
    public Optional<Juego> findById(Long id) {
        return juegos.findById(id).map(JuegoEntityMapper::aDominio);
    }

    @Override
    public Juego create(Juego juego) {
        DesarrolladoraEntity desarrolladora = buscarOCrear(juego.getDesarrolladora());
        JuegoEntity creada = juegos.save(JuegoEntityMapper.aEntidadNueva(juego, desarrolladora));
        return JuegoEntityMapper.aDominio(creada);
    }

    @Override
    public boolean update(Juego juego) {
        Optional<JuegoEntity> existente = juegos.findById(juego.getId());
        if (existente.isEmpty()) {
            return false;
        }
        JuegoEntityMapper.copiarEnEntidad(juego, buscarOCrear(juego.getDesarrolladora()), existente.get());
        return true;
    }

    @Override
    public boolean delete(Long id) {
        if (!juegos.existsById(id)) {
            return false;
        }
        juegos.deleteById(id);   // también borra sus reseñas (cascade)
        return true;
    }

    private DesarrolladoraEntity buscarOCrear(String nombre) {
        return desarrolladoras.findByNombre(nombre)
                .orElseGet(() -> desarrolladoras.save(new DesarrolladoraEntity(nombre)));
    }
}
