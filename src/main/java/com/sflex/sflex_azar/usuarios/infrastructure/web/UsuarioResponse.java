package com.sflex.sflex_azar.usuarios.infrastructure.web;

import lombok.Value;

/**
 * Clase que representa la respuesta de un usuario.
 */
@Value
public class UsuarioResponse {

    Long id;
    String nombre;
    Integer edad;
}