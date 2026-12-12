package com.sflex.sflex_azar.ejercicioa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase de prueba para la clase ProcesadorPersonas.
 *
 * Esta clase contiene pruebas unitarias que verifican el comportamiento
 * del método obtenerPersonasConEdadImpar de la clase ProcesadorPersonas.
 *
 * @author david-riascos
 * @version 1.0
 */
class ProcesadorPersonasTest {

    /**
     * Instancia de ProcesadorPersonas utilizada en las pruebas.
     */
    private final ProcesadorPersonas procesador = new ProcesadorPersonas();

    /**
     * Prueba que verifica que se lanza IllegalArgumentException cuando el mapa de personas es nulo.
     */
    @Test
    void lanzaExcepcionSiElMapaEsNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            procesador.obtenerPersonasConEdadImpar(null);
        });
    }

    /**
     * Prueba que verifica que se lanza IllegalArgumentException cuando el mapa de personas es vacío.
     */
    @Test
    void lanzaExcepcionSiElMapaEsVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            procesador.obtenerPersonasConEdadImpar(new HashMap<>());
        });
    }

    /**
     * Prueba que verifica que se lanza EdadInvalidaException cuando alguna edad es negativa.
     */
    @Test
    void lanzaExcepcionSiAlgunaEdadEsNegativa() {
        Map<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("Carlos", -30);
        assertThrows(EdadInvalidaException.class, () -> {
            procesador.obtenerPersonasConEdadImpar(personas);
        });

    }

    /**
     * Prueba que verifica que se retorna una lista vacía cuando no hay edades impares.
     */
    @Test
    void retornaListaVaciaSiNoHayEdadesImpares() {
        Map<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 24);
        personas.put("Carlos", 30);
        List<Persona> resultado = procesador.obtenerPersonasConEdadImpar(personas);
        assertTrue(resultado.isEmpty());    
    }

    /**
     * Prueba que verifica que se retorna una lista con las personas que tienen edad impar.
     */
    @Test
    void retornaListaConEdadesImpares() {
        Map<String, Integer> personas = new HashMap<>();
        personas.put("Ana", 25);
        personas.put("Carlos", 30);
        List<Persona> resultado = procesador.obtenerPersonasConEdadImpar(personas);
        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).getNombre());
        assertEquals(25, resultado.get(0).getEdad());

    }

}