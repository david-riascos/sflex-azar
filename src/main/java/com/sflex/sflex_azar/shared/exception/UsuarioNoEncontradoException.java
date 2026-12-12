package com.sflex.sflex_azar.shared.exception;

/**
 * Excepción que se lanza cuando un usuario no es encontrado.
 */
public class UsuarioNoEncontradoException extends RuntimeException {

    /**
     * Constructor que recibe un mensaje de error.
     *
     * @param message Mensaje de error.
     */
    public UsuarioNoEncontradoException(String message) {
        super(message);
    }

    /**
     * Constructor que recibe un mensaje de error y una causa.
     *
     * @param message Mensaje de error.
     * @param cause   Causa de la excepción.
     */
    public UsuarioNoEncontradoException(String message, Throwable cause) {
        super(message, cause);
    }

}