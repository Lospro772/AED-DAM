package ies.puesto.juegos.repository;

import ies.puesto.juegos.model.Usuario;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

/** Guarda usuarios, hashes BCrypt y roles en memoria; no persiste credenciales. */
@Repository
public class InMemoryUsuarioRepository {
    private final Map<String, Usuario> usuarios = new ConcurrentHashMap<>();

    public Optional<Usuario> buscar(String nombre) {
        return Optional.ofNullable(usuarios.get(nombre));
    }

    public void guardar(Usuario usuario) {
        usuarios.put(usuario.nombre(), usuario);
    }
}