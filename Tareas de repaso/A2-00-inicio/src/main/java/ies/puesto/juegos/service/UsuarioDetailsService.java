package ies.puesto.juegos.service;

import ies.puesto.juegos.repository.InMemoryUsuarioRepository;

import ies.puesto.juegos.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/** Spring Security le pide el usuario por su nombre y compara la clave recibida con el hash guardado. */
@Service
public class UsuarioDetailsService implements UserDetailsService {

    private InMemoryUsuarioRepository UsuarioRepository;

    @Autowired
    public UsuarioDetailsService(InMemoryUsuarioRepository usuarios) {
        this.UsuarioRepository = UsuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String nombre) {
        Usuario usuario = UsuarioRepository.buscar(nombre)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return User.withUsername(usuario.nombre()).password(usuario.claveHash()).roles(usuario.rol()).build();
    }
}