package ies.puesto.juegos.repository.memoria;

import ies.puesto.juegos.model.Juego;
import ies.puesto.juegos.repository.IJuegoRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

/**
 * Punto de partida: los juegos viven en memoria, como en las lecciones 05 a 08.
 * Al reiniciar la aplicación se pierden. Los demás perfiles los guardan de verdad.
 */
@Repository
@Profile("memoria")
public class JuegoMemoriaRepository implements IJuegoRepository {
    private final AtomicLong secuencia = new AtomicLong();
    private final ConcurrentSkipListMap<Long, Juego> juegos = new ConcurrentSkipListMap<>();

    public JuegoMemoriaRepository() {
        create(new Juego(null, "Rally Nebulosa", "Carreras", new BigDecimal("14.99"), "Estudio Píxel"));
        create(new Juego(null, "Castillo de Bits", "Aventura", new BigDecimal("9.99"), "Lumen Games"));
        create(new Juego(null, "Órbita Cero", "Estrategia", new BigDecimal("19.99"), "Estudio Píxel"));
    }

    @Override
    public List<Juego> findAll() {
        return List.copyOf(juegos.values());
    }

    @Override
    public Optional<Juego> findById(Long id) {
        return Optional.ofNullable(juegos.get(id));
    }

    @Override
    public Juego create(Juego juego) {
        Juego conId = juego.conId(secuencia.incrementAndGet());
        juegos.put(conId.getId(), conId);
        return conId;
    }

    @Override
    public boolean update(Juego juego) {
        return juegos.replace(juego.getId(), juego) != null;
    }

    @Override
    public boolean delete(Long id) {
        return juegos.remove(id) != null;
    }
}
