package org.utl.concierto.dto;

import org.utl.concierto.domain.Usuario;

/** Respuesta pública de un usuario, sin contraseña. */
public record UsuarioResponse(String id, String nombre, String email) {
    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getEmail());
    }
}
