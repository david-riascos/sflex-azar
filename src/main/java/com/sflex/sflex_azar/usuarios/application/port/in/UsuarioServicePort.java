package com.sflex.sflex_azar.usuarios.application.port.in;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz que define el contrato para el servicio de usuarios.
 */
public interface UsuarioServicePort {

    /**
     * Crea un nuevo usuario.
     *
     * @param usuario Usuario a crear.
     * @return Usuario creado.
     */
    Usuario create(Usuario usuario);

    /**
     * Obtiene todos los usuarios.
     *
     * @return Lista de usuarios.
     */
    List<Usuario> findAll();

    /**
     * Obtiene un usuario por su identificador.
     *
     * @param id Identificador del usuario.
     * @return Usuario encontrado o Optional.empty() si no se encuentra.
     */
    Optional<Usuario> findById(Long id);

    /**
     * Actualiza un usuario existente.
     *
     * @param id Identificador del usuario a actualizar.
     * @param usuario Usuario con los nuevos datos.
     * @return Usuario actualizado.
     */
    Usuario update(Long id, Usuario usuario);

    /**
     * Elimina un usuario por su identificador.
     *
     * @param id Identificador del usuario a eliminar.
     */
    void deleteById(Long id);

    /**
     * Obtiene la edad máxima de los usuarios.
     *
     * @return Edad máxima o Optional.empty() si no hay usuarios.
     */
    Optional<Integer> findMaxEdad();
}
