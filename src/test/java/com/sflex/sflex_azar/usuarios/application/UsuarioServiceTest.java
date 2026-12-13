package com.sflex.sflex_azar.usuarios.application;

import com.sflex.sflex_azar.shared.exception.UsuarioNoEncontradoException;
import com.sflex.sflex_azar.usuarios.application.port.out.UsuarioRepositoryPort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para la clase UsuarioService.
 */
@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    /**
     * Mock del repositorio de usuarios.
     */
    @Mock
    private UsuarioRepositoryPort usuarioRepositoryPort;

    /**
     * Instancia de UsuarioService con los mocks inyectados.
     */
    @InjectMocks
    private UsuarioService usuarioService;

    /**
     * Prueba que verifica la creación de un usuario.
     */
    @Test
    void creaUnUsuarioCorrectamente() {
        Usuario nuevo = new Usuario(null, "Ana", 25);
        Usuario guardado = new Usuario(1L, "Ana", 25);
        when(usuarioRepositoryPort.save(nuevo)).thenReturn(guardado);

        Usuario resultado = usuarioService.create(nuevo);

        assertEquals(1L, resultado.getId());
        assertEquals("Ana", resultado.getNombre());
    }

    /**
     * Prueba que verifica la obtención de un usuario por ID.
     */
    @Test
    void encuentraUnUsuarioPorId() {
        Usuario usuario = new Usuario(1L, "Ana", 25);
        when(usuarioRepositoryPort.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Ana", resultado.get().getNombre());
    }

    /**
     * Prueba que verifica que se lanza una excepción al actualizar un usuario que no existe.
     */
    @Test
    void lanzaExcepcionAlActualizarUsuarioInexistente() {
        when(usuarioRepositoryPort.findById(999L)).thenReturn(Optional.empty());
        Usuario datosActualizados = new Usuario(null, "X", 1);

        assertThrows(UsuarioNoEncontradoException.class, () -> usuarioService.update(999L, datosActualizados));
    }

    /**
     * Prueba que verifica que se devuelve un valor vacío si no hay usuarios para la edad máxima.
     */
    @Test
    void devuelveVacioSiNoHayUsuariosParaEdadMaxima() {
        when(usuarioRepositoryPort.findMaxEdad()).thenReturn(Optional.empty());

        Optional<Integer> resultado = usuarioService.findMaxEdad();

        assertTrue(resultado.isEmpty());
    }
}