package com.sflex.sflex_azar.usuarios.infrastructure.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Value;

/**
 * Clase que representa la solicitud de creación o actualización de un usuario.
 */
@Value
public class UsuarioRequest {

    /**
     * Nombre del usuario.
     */
    @NotBlank(message = "El nombre es obligatorio")
    String nombre;

    /**
     * Edad del usuario.
     */
    @NotNull(message = "La edad es obligatoria")
    @Positive(message = "La edad debe ser mayor que 0")
    Integer edad;
}