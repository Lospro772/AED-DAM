package ies.puesto.juegos.repository.jpa; 

import ies.puesto.juegos.entity.JuegoEntity;
import ies.puesto.juegos.entity.ResenaEntity;
import ies.puesto.juegos.mapper.ResenaEntityMapper;

import ies.puesto.juegos.model.Resena;
import ies.puesto.juegos.repository.IResenaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/** Implementa IResenaRepository con Spring Data. Una reseña necesita la entidad de su juego. */
@Repository
@Profile("jpa")
@Transactional
public class ResenaJpaRepository implements IResenaRepository {
    private final ResenaSpringDataRepository resenas;
    private final JuegoSpringDataRepository juegos;

    public ResenaJpaRepository(ResenaSpringDataRepository resenas, JuegoSpringDataRepository juegos) {
        this.resenas = resenas;
        this.juegos = juegos;
    }

    @Override
    public List<Resena> findByJuego(long juegoId) {
        return resenas.findByJuegoIdOrderByIdAsc(juegoId).stream().map(ResenaEntityMapper::aDominio).toList();
    }

    @Override
    public Optional<Resena> findById(long juegoId, long resenaId) {
        return resenas.findByIdAndJuegoId(resenaId, juegoId).map(ResenaEntityMapper::aDominio);
    }

    @Override
    public Resena create(Resena resena) {
        JuegoEntity juego = juegos.findById(resena.getJuegoId()).orElseThrow();
        ResenaEntity creada = resenas.save(ResenaEntityMapper.aEntidadNueva(resena, juego));
        return ResenaEntityMapper.aDominio(creada);
    }
}
