package com.sflex.sflex_azar.usuarios.application.port.out;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz que define el contrato para el repositorio de usuarios.
 */
public interface UsuarioRepositoryPort {

    /**
     * Guarda un usuario en el repositorio.
     *
     * @param usuario Usuario a guardar.
     * @return Usuario guardado.
     */
    Usuario save(Usuario usuario);

    /**
     * Obtiene todos los usuarios del repositorio.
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
