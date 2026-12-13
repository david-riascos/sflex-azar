package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre la entidad JPA y el dominio.
 */
@Component
public class UsuarioPersistenceMapper {

    /**
     * Convierte una entidad JPA a un objeto de dominio.
     *
     * @param entity Entidad JPA a convertir.
     * @return Objeto de dominio correspondiente.
     */
    public Usuario toDomain(UsuarioJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Usuario(entity.getId(), entity.getNombre(), entity.getEdad());
    }

    /**
     * Convierte un objeto de dominio a una entidad JPA.
     *
     * @param usuario Objeto de dominio a convertir.
     * @return Entidad JPA correspondiente.
     */
    public UsuarioJpaEntity toEntity(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioJpaEntity(usuario.getId(), usuario.getNombre(), usuario.getEdad());
    }
}