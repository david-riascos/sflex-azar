package com.sflex.sflex_azar.usuarios.domain;

/**
 * Clase que representa un usuario.
 */
public class Usuario {

    /**
     * Identificador único del usuario.
     */
    private final Long id;

    /**
     * Nombre del usuario.
     */
    private final String nombre;

    /**
     * Edad del usuario.
     */
    private final Integer edad;

    /**
     * Constructor con parámetros.
     *
     * @param id     Identificador único del usuario.
     * @param nombre Nombre del usuario.
     * @param edad   Edad del usuario.
     */
    public Usuario(Long id, String nombre, Integer edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Obtiene el identificador único del usuario.
     *
     * @return Identificador único del usuario.
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return Nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la edad del usuario.
     *
     * @return Edad del usuario.
     */
    public Integer getEdad() {
        return edad;
    }

}
