package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceMapper {

    public Usuario toDomain(UsuarioJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Usuario(entity.getId(), entity.getNombre(), entity.getEdad());
    }

    public UsuarioJpaEntity toEntity(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioJpaEntity(usuario.getId(), usuario.getNombre(), usuario.getEdad());
    }
}