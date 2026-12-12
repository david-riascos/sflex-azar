package com.sflex.sflex_azar.usuarios.application;

import java.util.Optional;
import java.util.List;
import com.sflex.sflex_azar.usuarios.application.port.out.UsuarioRepositoryPort;
import com.sflex.sflex_azar.shared.exception.UsuarioNoEncontradoException;
import com.sflex.sflex_azar.usuarios.application.port.in.UsuarioServicePort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;

import org.springframework.stereotype.Service;

/**
 * Servicio que implementa la lógica de negocio para la gestión de usuarios.
 *
 */
@Service
public class UsuarioService implements UsuarioServicePort {

    /**
     * Repositorio de usuarios.
     */
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    /**
     * Constructor que inyecta el repositorio de usuarios.
     *
     * @param usuarioRepositoryPort Repositorio de usuarios.
     */
    public UsuarioService(UsuarioRepositoryPort usuarioRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    /**
     * Crea un nuevo usuario.
     *
     * @param usuario Usuario a crear.
     * @return Usuario creado.
     */
    public Usuario create(Usuario usuario) {
        return usuarioRepositoryPort.save(usuario);
    }

    /**
     * Obtiene todos los usuarios.
     *
     * @return Lista de usuarios.
     */
    public List<Usuario> findAll() {
        return usuarioRepositoryPort.findAll();
    }

    /**
     * Obtiene un usuario por su ID.
     *
     * @param id ID del usuario.
     * @return Usuario encontrado o vacío si no se encuentra.
     */
    public Optional<Usuario> findById(Long id) {
        return usuarioRepositoryPort.findById(id);
    }

    /**
     * Actualiza un usuario existente.
     *
     * @param id      ID del usuario a actualizar.
     * @param usuario Datos actualizados del usuario.
     * @return Usuario actualizado.
     */
    public Usuario update(Long id, Usuario usuario) {
        Optional<Usuario> existingUsuario = usuarioRepositoryPort.findById(id);
        if (existingUsuario.isPresent()) {
            Usuario updatedUsuario = new Usuario(id, usuario.getNombre(), usuario.getEdad());
            return usuarioRepositoryPort.save(updatedUsuario);
        } else {
            throw new UsuarioNoEncontradoException("Usuario no encontrado con id: " + id);
        }
    }

    /**
     * Elimina un usuario por su ID.
     *
     * @param id ID del usuario a eliminar.
     */
    public void deleteById(Long id) {
        Optional<Usuario> existingUsuario = usuarioRepositoryPort.findById(id);
        if (existingUsuario.isPresent()) {
            usuarioRepositoryPort.deleteById(id);
        } else {
            throw new UsuarioNoEncontradoException("Usuario no encontrado con id: " + id);
        }
    }

    /**
     * Encuentra la edad máxima entre los usuarios.
     *
     * @return Edad máxima o vacío si no hay usuarios.
     */
    public Optional<Integer> findMaxEdad() {
        return usuarioRepositoryPort.findMaxEdad();
    }

}
