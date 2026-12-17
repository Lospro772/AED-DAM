package ies.puesto.juegos.config;

import ies.puesto.juegos.repository.InMemoryUsuarioRepository;

import ies.puesto.juegos.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Al arrancar, inicializa en memoria los dos usuarios de PIXEL PLAY con las claves de la configuración. */
@Component
public class UsuariosIniciales implements CommandLineRunner {
    private final InMemoryUsuarioRepository usuarios;
    private final PasswordEncoder codificador;
    private final String adminClave;
    private final String jugadorClave;

    public UsuariosIniciales(InMemoryUsuarioRepository usuarios, PasswordEncoder codificador,
                             @Value("${pixelplay.usuarios.adminClave}") String adminClave,
                             @Value("${pixelplay.usuarios.jugadorClave}") String jugadorClave) {
        this.usuarios = usuarios;
        this.codificador = codificador;
        this.adminClave = adminClave;
        this.jugadorClave = jugadorClave;
    }

    @Override
    public void run(String... args) {
        guardar("admin", adminClave, "ADMIN");
        guardar("ana", jugadorClave, "JUGADOR");
    }

    private void guardar(String nombre, String clave, String rol) {
        usuarios.guardar(new Usuario(nombre, codificador.encode(clave), rol));
    }
}