package com.sflex.sflex_azar.ejercicioa;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Clase que procesa una tabla de personas y obtiene aquellas con edad impar.
 *
 * Esta clase proporciona un método para filtrar personas según su edad.
 *
 * @author david-riascos
 * @version 1.0
 */
public class ProcesadorPersonas {

    /**
     * Obtiene una lista de personas con edad impar a partir de una tabla de personas.
     *
     * @param personas tabla de personas con sus edades
     * @return lista de personas con edad impar
     * @throws IllegalArgumentException si la tabla es nula o vacía
     * @throws EdadInvalidaException si alguna persona tiene edad negativa
     */
    public List<Persona> obtenerPersonasConEdadImpar(Map<String, Integer> personas) {

        if (personas == null || personas.isEmpty()) {
            throw new IllegalArgumentException("La tabla de personas no puede ser nula o vacía");
        }

        List<Persona> resultado = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : personas.entrySet()) {
            String nombre = entry.getKey();
            Integer edad = entry.getValue();

            if(edad < 0) {
                throw new EdadInvalidaException("La edad de " + nombre + " es inválida ", edad);
            }

            if (edad % 2 != 0) {
                resultado.add(new Persona(nombre, edad));
            }
        }
        return resultado;
    }

}
