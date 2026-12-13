package com.sflex.sflex_azar.shared.exception;

import lombok.Value;
import java.time.LocalDateTime;

/**
 * Clase que representa la respuesta de error de la API.
 */
@Value
public class ApiErrorResponse {
    LocalDateTime timestamp;
    int status;
    String mensaje;
}