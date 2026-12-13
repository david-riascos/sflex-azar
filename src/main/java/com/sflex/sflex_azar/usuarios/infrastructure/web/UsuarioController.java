package com.sflex.sflex_azar.usuarios.infrastructure.web;

import com.sflex.sflex_azar.shared.exception.UsuarioNoEncontradoException;
import com.sflex.sflex_azar.usuarios.application.port.in.UsuarioServicePort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de usuarios.
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    /**
     * Servicio de usuarios.
     */
    private final UsuarioServicePort usuarioServicePort;
    
    /**
     * Mapper para convertir entre la capa web y el dominio.
     */
    private final UsuarioWebMapper usuarioWebMapper;

    /**
     * Constructor que inyecta el servicio de usuarios y el mapper.
     *
     * @param usuarioServicePort Servicio de usuarios.
     * @param usuarioWebMapper Mapper para convertir entre la capa web y el dominio.
     */
    public UsuarioController(UsuarioServicePort usuarioServicePort, UsuarioWebMapper usuarioWebMapper) {
        this.usuarioServicePort = usuarioServicePort;
        this.usuarioWebMapper = usuarioWebMapper;
    }

    /**
     * Crea un nuevo usuario.
     *
     * @param request Solicitud de creación de usuario.
     * @return Respuesta con el usuario creado.
     */
    @PostMapping
    public ResponseEntity<UsuarioResponse> crear(@Valid @RequestBody UsuarioRequest request) {
        Usuario creado = usuarioServicePort.create(usuarioWebMapper.toDomain(request));
        return ResponseEntity.status(201).body(usuarioWebMapper.toResponse(creado));
    }


    /**
     * Lista todos los usuarios.
     *
     * @return Lista de respuestas con los usuarios.
     */
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarTodos() {
        List<UsuarioResponse> usuarios = usuarioServicePort.findAll().stream()
                .map(usuarioWebMapper::toResponse)
                .toList();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * Obtiene un usuario por su ID.
     *
     * @param id ID del usuario.
     * @return Respuesta con el usuario encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> obtenerPorId(@PathVariable Long id) {
        Usuario usuario = usuarioServicePort.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado con id: " + id));
        return ResponseEntity.ok(usuarioWebMapper.toResponse(usuario));
    }

    /**
     * Actualiza un usuario existente.
     *
     * @param id ID del usuario a actualizar.
     * @param request Solicitud de actualización de usuario.
     * @return Respuesta con el usuario actualizado.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest request) {
        Usuario actualizado = usuarioServicePort.update(id, usuarioWebMapper.toDomain(request));
        return ResponseEntity.ok(usuarioWebMapper.toResponse(actualizado));
    }

    /**
     * Elimina un usuario por su ID.
     *
     * @param id ID del usuario a eliminar.
     * @return Respuesta sin contenido.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioServicePort.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtiene la edad máxima entre todos los usuarios.
     *
     * @return Respuesta con la edad máxima encontrada.
     */
    @GetMapping("/edad-maxima")
    public ResponseEntity<Integer> obtenerEdadMaxima() {
        Integer edadMaxima = usuarioServicePort.findMaxEdad()
                .orElseThrow(() -> new UsuarioNoEncontradoException("No hay usuarios registrados"));
        return ResponseEntity.ok(edadMaxima);
    }
}