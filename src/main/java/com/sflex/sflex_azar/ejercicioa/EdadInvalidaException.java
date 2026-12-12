package com.sflex.sflex_azar.ejercicioa;

/**
 * Excepción personalizada para indicar que se ha encontrado una edad inválida (negativa).
 *
 * Esta excepción se lanza cuando se intenta procesar una persona con edad negativa.
 *
 * @author david-riascos
 * @version 1.0
 */
public class EdadInvalidaException extends RuntimeException {

    private final int edad;

    /**
     * Crea una nueva instancia de EdadInvalidaException con un mensaje y la edad inválida.
     *
     * @param message mensaje de error
     * @param edad    edad inválida (negativa)
     */
    public EdadInvalidaException(String message, int edad) {
        super(message);
        this.edad = edad;
    }

    /**
     * Obtiene la edad inválida que causó la excepción.
     *
     * @return edad inválida (negativa)
     */
    public int getEdadInvalida() {
        return edad;
    }

}
