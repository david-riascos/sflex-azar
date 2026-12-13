package com.sflex.sflex_azar.usuarios.infrastructure.web;

import com.sflex.sflex_azar.shared.exception.GlobalExceptionHandler;
import com.sflex.sflex_azar.shared.exception.UsuarioNoEncontradoException;
import com.sflex.sflex_azar.usuarios.application.port.in.UsuarioServicePort;
import com.sflex.sflex_azar.usuarios.domain.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas unitarias para la clase UsuarioController.
 */
@WebMvcTest(UsuarioController.class)
@Import({UsuarioWebMapper.class, GlobalExceptionHandler.class})
class UsuarioControllerTest {

    /**
     * MockMvc para realizar las pruebas de integración del controlador.
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * ObjectMapper para convertir objetos a JSON y viceversa.
     */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Mock del servicio de usuarios.
     */
    @MockitoBean
    private UsuarioServicePort usuarioServicePort;

    /**
     * Prueba que verifica la creación de un usuario y la respuesta HTTP 201.
     */
    @Test
    void creaUnUsuarioYRetorna201() throws Exception {
        Usuario creado = new Usuario(1L, "Ana", 25);
        when(usuarioServicePort.create(any(Usuario.class))).thenReturn(creado);

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new UsuarioRequest("Ana", 25))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Ana"));
    }

    /**
     * Prueba que verifica que se retorna un error 400 si el nombre del usuario está vacío.
     */
    @Test
    void retorna400SiNombreEsVacio() throws Exception {
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new UsuarioRequest("", 25))))
                .andExpect(status().isBadRequest());
    }

    /**
     * Prueba que verifica que se retorna un error 400 si la edad del usuario es negativa.
     */
    @Test
    void retorna400SiEdadEsNegativa() throws Exception {
        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new UsuarioRequest("Ana", -5))))
                .andExpect(status().isBadRequest());
    }

    /**
     * Prueba que verifica que se retorna un error 404 si el usuario no existe.
     */
    @Test
    void retorna404SiElUsuarioNoExiste() throws Exception {
        when(usuarioServicePort.findById(999L))
                .thenThrow(new UsuarioNoEncontradoException("Usuario no encontrado con id: 999"));

        mockMvc.perform(get("/usuarios/999"))
                .andExpect(status().isNotFound());
    }

    /**
     * Prueba que verifica la obtención de todos los usuarios.
     */
    @Test
    void listaTodosLosUsuarios() throws Exception {
        when(usuarioServicePort.findAll()).thenReturn(List.of(new Usuario(1L, "Ana", 25)));

        mockMvc.perform(get("/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Ana"));
    }
}