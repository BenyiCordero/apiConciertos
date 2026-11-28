package org.utl.concierto.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.utl.concierto.domain.Usuario;
import org.utl.concierto.dto.LoginRequest;
import org.utl.concierto.dto.UsuarioRequest;
import org.utl.concierto.dto.UsuarioResponse;
import org.utl.concierto.exception.ConflictException;
import org.utl.concierto.exception.UnauthorizedException;
import org.utl.concierto.repository.UsuarioRepository;
import org.utl.concierto.service.UsuarioService;

/** Lógica de registro e inicio de sesión con contraseñas BCrypt. */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UsuarioResponse registrar(UsuarioRequest request) {
        String email = request.email().trim().toLowerCase();
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ConflictException("Ya existe un usuario con ese correo");
        }

        Usuario usuario = new Usuario(
                request.nombre().trim(),
                email,
                passwordEncoder.encode(request.password())
        );
        return UsuarioResponse.from(repository.save(usuario));
    }

    @Override
    public UsuarioResponse iniciarSesion(LoginRequest request) {
        Usuario usuario = repository.findByEmailIgnoreCase(request.email().trim())
                .orElseThrow(() -> new UnauthorizedException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new UnauthorizedException("Correo o contraseña incorrectos");
        }
        return UsuarioResponse.from(usuario);
    }
}
