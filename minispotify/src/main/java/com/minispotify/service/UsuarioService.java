package com.minispotify.service;

import com.minispotify.model.Usuario;
import com.minispotify.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean registrar(String username, String password) {
        if (usuarioRepository.existsByUsername(username)) {
            return false;
        }
        String encodedPassword = passwordEncoder.encode(password);
        // Por defecto todos los nuevos usuarios registrados son USER
        usuarioRepository.save(username, encodedPassword, "ROLE_USER");
        return true;
    }

    public boolean existsByUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }
}
