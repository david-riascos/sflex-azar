package com.sflex.sflex_azar.shared.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.stream.Collectors;

/**
 * Clase que maneja las excepciones globales de la aplicación.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja la excepción UsuarioNoEncontradoException.
     *
     * @param e Excepción lanzada.
     * @return Respuesta con el error.
     */
    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> manejarUsuarioNoEncontrado(UsuarioNoEncontradoException e) {
        ApiErrorResponse error = new ApiErrorResponse(
                LocalDateTime.now(ZoneOffset.UTC), HttpStatus.NOT_FOUND.value(), e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Maneja la excepción MethodArgumentNotValidException.
     *
     * @param e Excepción lanzada.
     * @return Respuesta con el error.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> manejarValidacion(MethodArgumentNotValidException e) {
        String mensaje = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "Error de validación")
                .collect(Collectors.joining("; "));
        ApiErrorResponse error = new ApiErrorResponse(
                LocalDateTime.now(ZoneOffset.UTC), HttpStatus.BAD_REQUEST.value(), mensaje);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Maneja la excepción Exception.
     *
     * @param e Excepción lanzada.
     * @return Respuesta con el error.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> manejarError(Exception e) {
        ApiErrorResponse error = new ApiErrorResponse(
                LocalDateTime.now(ZoneOffset.UTC), HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error interno del servidor");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}