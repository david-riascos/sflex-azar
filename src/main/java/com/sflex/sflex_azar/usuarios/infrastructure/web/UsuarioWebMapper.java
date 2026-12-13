package com.sflex.sflex_azar.usuarios.infrastructure.web;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre la capa web y el dominio.
 */
@Component
public class UsuarioWebMapper {

    /**
     * Convierte una solicitud de usuario a un objeto de dominio.
     *
     * @param request Solicitud de usuario a convertir.
     * @return Objeto de dominio correspondiente.
     */
    public Usuario toDomain(UsuarioRequest request) {
        return new Usuario(null, request.getNombre(), request.getEdad());
    }

    /**
     * Convierte un objeto de dominio a una respuesta de usuario.
     *
     * @param usuario Objeto de dominio a convertir.
     * @return Respuesta de usuario correspondiente.
     */
    public UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNombre(), usuario.getEdad());
    }
}