package org.utl.concierto.service;

import org.utl.concierto.dto.LoginRequest;
import org.utl.concierto.dto.UsuarioRequest;
import org.utl.concierto.dto.UsuarioResponse;

public interface UsuarioService {
    UsuarioResponse registrar(UsuarioRequest request);
    UsuarioResponse iniciarSesion(LoginRequest request);
}
