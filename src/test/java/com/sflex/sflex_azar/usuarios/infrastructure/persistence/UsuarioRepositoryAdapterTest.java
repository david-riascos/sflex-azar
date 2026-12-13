package com.sflex.sflex_azar.usuarios.infrastructure.persistence;

import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase UsuarioRepositoryAdapter.
 */
@DataJpaTest
class UsuarioRepositoryAdapterTest {

    /**
     * Repositorio JPA para la entidad Usuario.
     */
    @Autowired
    private UsuarioJpaRepository usuarioJpaRepository;

    /**
     * Instancia de UsuarioRepositoryAdapter para realizar las pruebas.
     */
    private UsuarioRepositoryAdapter usuarioRepositoryAdapter;

    /**
     * Configuración inicial antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        usuarioRepositoryAdapter = new UsuarioRepositoryAdapter(usuarioJpaRepository, new UsuarioPersistenceMapper());
    }

    /**
     * Prueba que verifica la creación y búsqueda de un usuario.
     */
    @Test
    void guardaYEncuentraUnUsuario() {
        Usuario guardado = usuarioRepositoryAdapter.save(new Usuario(null, "Ana", 25));

        Optional<Usuario> encontrado = usuarioRepositoryAdapter.findById(guardado.getId());

        assertTrue(encontrado.isPresent());
        assertEquals("Ana", encontrado.get().getNombre());
    }

    /**
     * Prueba que verifica la obtención de todos los usuarios.
     */
    @Test
    void listaTodosLosUsuarios() {
        usuarioRepositoryAdapter.save(new Usuario(null, "Ana", 25));
        usuarioRepositoryAdapter.save(new Usuario(null, "Carlos", 30));

        List<Usuario> usuarios = usuarioRepositoryAdapter.findAll();

        assertEquals(2, usuarios.size());
    }

    /**
     * Prueba que verifica la obtención de la edad máxima entre los usuarios.
     */
    @Test
    void devuelveLaEdadMaximaCorrecta() {
        usuarioRepositoryAdapter.save(new Usuario(null, "Ana", 25));
        usuarioRepositoryAdapter.save(new Usuario(null, "Carlos", 40));

        Optional<Integer> edadMaxima = usuarioRepositoryAdapter.findMaxEdad();

        assertEquals(Optional.of(40), edadMaxima);
    }

    /**
     * Prueba que verifica que se devuelve un valor vacío si no hay usuarios para la edad máxima.
     */
    @Test
    void devuelveVacioSiNoHayUsuariosParaEdadMaxima() {
        Optional<Integer> edadMaxima = usuarioRepositoryAdapter.findMaxEdad();

        assertTrue(edadMaxima.isEmpty());
    }

    /**
     * Prueba que verifica la eliminación de un usuario.
     */
    @Test
    void eliminaUnUsuario() {
        Usuario guardado = usuarioRepositoryAdapter.save(new Usuario(null, "Ana", 25));

        usuarioRepositoryAdapter.deleteById(guardado.getId());

        assertTrue(usuarioRepositoryAdapter.findById(guardado.getId()).isEmpty());
    }
}