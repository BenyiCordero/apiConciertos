package org.utl.concierto.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.utl.concierto.domain.Usuario;

import java.util.Optional;

/** Acceso a la colección de usuarios. */
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Optional<Usuario> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
