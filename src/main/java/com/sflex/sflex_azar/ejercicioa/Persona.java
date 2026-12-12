
package com.sflex.sflex_azar.ejercicioa;

/**
 * Representa una persona con su nombre y edad.
 *
 * Esta clase permite consultar los datos básicos
 * de una persona.
 *
 * @author david-riascos
 * @version 1.0
 */
public class Persona {

    /** Nombre de la persona. */
    private final String nombre;

    /** Edad de la persona en años. */
    private final int edad;

    /**
     * Crea una persona con su nombre y edad.
     *
     * @param nombre nombre de la persona
     * @param edad   edad de la persona en años
     */
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la edad de la persona.
     *
     * @return edad de la persona en años
     */
    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}';
    }
}
