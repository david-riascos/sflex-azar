# sflex-azar

API REST desarrollada con Spring Boot 4.2.0, Java 17 y Maven, con un frontend Angular
(`frontend/`) que la consume.

## Documentación adicional

- [Respuestas a conceptos teóricos](https://docs.google.com/document/d/19uNR-Lp8uh6Gn_Ilc5X5aCrrU82nYns584r14d3DFgM/edit?usp=sharing)

## Tecnologías

- Spring Boot (Web MVC, Validation, Data JPA)
- H2 (base de datos en memoria)
- Lombok
- springdoc-openapi (documentación OpenAPI/Swagger)
- JUnit 5

## Arquitectura

El proyecto combina dos enfoques según la complejidad de cada módulo:

- **`ejercicioa`**: solución simple y autocontenida, sin capas adicionales (no requiere persistencia
  ni orquestación de dependencias externas).
- **`usuarios`**: arquitectura hexagonal (puertos y adaptadores). El dominio (`domain/`) es un
  modelo puro, sin dependencias de Spring ni JPA. La capa `application/` expone puertos de entrada
  (casos de uso) y depende de puertos de salida para la persistencia, sin conocer su implementación.
  La capa `infrastructure/` contiene los adaptadores reales: persistencia con Spring Data JPA/H2 y
  la capa web (controladores REST). Este enfoque aísla las reglas de negocio de los detalles
  técnicos y facilita cambiar la implementación de persistencia sin tocar la lógica de negocio.

## Estructura del proyecto

```
src/main/java/com/sflex/sflex_azar/
├── SflexAzarApplication.java   # Punto de entrada de la aplicación Spring Boot
│
├── ejercicioa/
│   ├── Persona.java                 # Modelo inmutable (nombre, edad)
│   ├── EdadInvalidaException.java   # Excepción personalizada para edades negativas
│   └── ProcesadorPersonas.java      # Validación y filtrado de edades impares sobre un Map
│
├── usuarios/
│   ├── domain/
│   │   └── Usuario.java                      # Modelo de dominio puro (sin Spring, sin JPA)
│   │
│   ├── application/
│   │   ├── port/
│   │   │   ├── in/
│   │   │   │   └── UsuarioServicePort.java   # Puerto de entrada: casos de uso (crear, listar, edad máxima)
│   │   │   └── out/
│   │   │       └── UsuarioRepositoryPort.java # Puerto de salida: contrato de persistencia
│   │   └── UsuarioService.java                # Orquesta la lógica de negocio, depende solo de puertos
│   │
│   └── infrastructure/
│       ├── persistence/
│       │   ├── UsuarioJpaEntity.java          # Entidad JPA (persistencia real en H2)
│       │   ├── UsuarioJpaRepository.java      # Repositorio Spring Data JPA
│       │   ├── UsuarioRepositoryAdapter.java  # Implementa el puerto de salida
│       │   └── UsuarioPersistenceMapper.java  # Mapea Usuario (dominio) <-> UsuarioJpaEntity
│       └── web/
│           ├── UsuarioController.java         # Adaptador de entrada REST (@RestController)
│           ├── UsuarioRequest.java            # DTO de entrada, con validaciones Jakarta
│           ├── UsuarioResponse.java           # DTO de salida
│           └── UsuarioWebMapper.java          # Mapea DTOs <-> Usuario (dominio)
│
└── shared/
    └── exception/
        ├── ApiErrorResponse.java      # Cuerpo estándar de error
        └── GlobalExceptionHandler.java # Manejo centralizado de excepciones (@RestControllerAdvice)

src/test/java/com/sflex/sflex_azar/
├── ejercicioa/
│   └── ProcesadorPersonasTest.java  # Pruebas unitarias JUnit 5
│
└── usuarios/
    ├── application/
    │   └── UsuarioServiceTest.java           # Unitaria: UsuarioRepositoryPort mockeado (Mockito)
    └── infrastructure/
        ├── persistence/
        │   └── UsuarioRepositoryAdapterTest.java # @DataJpaTest contra H2 real (consulta de edad máxima)
        └── web/
            └── UsuarioControllerTest.java     # @WebMvcTest + MockMvc, UsuarioServicePort mockeado
```

## Funcionalidad

- **`ejercicioa`**: procesamiento de un `Map<String, Integer>` (nombre → edad): valida que no sea
  nulo/vacío, valida que no existan edades negativas, y retorna únicamente las personas con edad impar.
- **`usuarios`**: API REST para crear y consultar usuarios (nombre, edad), con validación de datos
  de entrada, persistencia en H2 y consulta de edad máxima.

## Documentación de la API

Con la aplicación corriendo, la documentación interactiva (Swagger UI) está disponible en:

```
http://localhost:8080/swagger-ui.html
```

**Evidencia de ejecución:**

| `POST /usuarios` | `GET /usuarios/{id}` |
|---|---|
| ![POST /usuarios](docs/evidencia-pruebas/swagger-post-usuarios.png) | ![GET /usuarios/{id}](docs/evidencia-pruebas/swagger-get-usuario-por-id.png) |

## Estrategia de pruebas

### Backend (JUnit 5)

El módulo `usuarios` se prueba en tres niveles, cada uno con un propósito distinto, más las
pruebas del `ejercicioa`:

- **Unitarias (`UsuarioServiceTest`)**: prueban la lógica de negocio de forma aislada, mockeando
  `UsuarioRepositoryPort` con Mockito. No levantan contexto de Spring ni tocan la base de datos.
  - `creaUnUsuarioCorrectamente`: verifica que `create` delega en el puerto de salida y devuelve
    el usuario guardado (con el ID ya asignado).
  - `encuentraUnUsuarioPorId`: verifica que `findById` retorna el usuario cuando existe.
  - `lanzaExcepcionAlActualizarUsuarioInexistente`: verifica que `update` lanza
    `UsuarioNoEncontradoException` si el ID no existe.
  - `devuelveVacioSiNoHayUsuariosParaEdadMaxima`: verifica que `findMaxEdad` propaga un
    `Optional` vacío cuando no hay usuarios registrados.

  ![Ejecución de UsuarioServiceTest](docs/evidencia-pruebas/test-usuario-service.png)

- **Slice de persistencia (`UsuarioRepositoryAdapterTest`)**: usan `@DataJpaTest` contra H2 real
  (sin mocks) para validar que las consultas, en especial la de edad máxima, funcionan correctamente.
  - `guardaYEncuentraUnUsuario`: verifica que `save` persiste y `findById` recupera el mismo usuario.
  - `listaTodosLosUsuarios`: verifica que `findAll` retorna todos los usuarios guardados.
  - `devuelveLaEdadMaximaCorrecta`: verifica que `findMaxEdad` calcula correctamente el máximo
    (consulta JPQL `MAX(u.edad)`) con datos reales en la base.
  - `devuelveVacioSiNoHayUsuariosParaEdadMaxima`: verifica el caso sin usuarios en la base.
  - `eliminaUnUsuario`: verifica que `deleteById` borra el registro de la base de datos.

  ![Ejecución de UsuarioRepositoryAdapterTest](docs/evidencia-pruebas/test-usuario-repository-adapter.png)

- **Slice web (`UsuarioControllerTest`)**: usan `@WebMvcTest` y `MockMvc`, mockeando
  `UsuarioServicePort`, para validar el contrato HTTP (status codes, validación de `@RequestBody`,
  formato de errores) sin depender de la lógica de negocio real.
  - `creaUnUsuarioYRetorna201`: verifica que `POST /usuarios` responde `201` con el usuario creado.
  - `retorna400SiNombreEsVacio`: verifica que un nombre vacío es rechazado con `400`.
  - `retorna400SiEdadEsNegativa`: verifica que una edad negativa es rechazada con `400`.
  - `retorna404SiElUsuarioNoExiste`: verifica que `GET /usuarios/{id}` responde `404` cuando el
    servicio lanza `UsuarioNoEncontradoException`.
  - `listaTodosLosUsuarios`: verifica que `GET /usuarios` responde `200` con el listado completo.

  ![Ejecución de UsuarioControllerTest](docs/evidencia-pruebas/test-usuario-controller.png)

- **`ProcesadorPersonasTest`** (ejercicio A): valida el procesamiento del `Map<String, Integer>`
  (`lanzaExcepcionSiElMapaEsNulo`, `lanzaExcepcionSiElMapaEsVacio`,
  `lanzaExcepcionSiAlgunaEdadEsNegativa`, `retornaListaVaciaSiNoHayEdadesImpares`,
  `retornaListaConEdadesImpares`).

  ![Ejecución de ProcesadorPersonasTest](docs/evidencia-pruebas/test-procesador-personas.png)

### Frontend (Jasmine + Karma)

El frontend tiene 44 pruebas unitarias/de componente (todas en verde), ejecutables con
`ng test --watch=false --browsers=ChromeHeadless` desde `frontend/`. Cada pieza se prueba de
forma aislada: las llamadas HTTP se simulan con `HttpClientTestingModule` o con un doble de
`UsuarioService` (`jasmine.createSpyObj`), según qué se esté probando.

- **`usuario.service.spec.ts`**: verifica que cada método arma la URL, el verbo HTTP y el body
  correctos (`listar`, `obtenerEdadMaxima`, `crear`, `actualizar`, `eliminar`), sin backend real.
- **`lista-usuarios.component.spec.ts`**: filtrado case-insensitive, lista vacía sin
  coincidencias, emisión del nombre seleccionado por `@Output()`, y que el DOM solo muestra
  nombres (nunca la edad).
- **`usuario-form.component.spec.ts`**: validaciones (nombre requerido, edad mínima 1), que un
  formulario inválido no emite nada, cambio de modo crear/editar al recibir `usuarioEditar` por
  `@Input()`, y el contenido exacto de los eventos `crear`/`actualizar` emitidos.
- **`usuarios-admin.component.spec.ts`**: Title Case en la tabla, que eliminar exige pasar por
  `solicitarEliminar()` antes de emitir el evento (el modal de confirmación bloquea el borrado
  inmediato), y el reenvío de eventos entre el formulario hijo y su propio padre.
- **`usuarios-page.component.spec.ts`**: con `UsuarioService` mockeado, que `ngOnInit()` carga el
  listado y la edad máxima, que seleccionar un nombre busca su edad en los datos ya cargados, y
  que cada operación CRUD recarga los datos al completarse.

Ver [`frontend/README.md`](frontend/README.md) para el detalle completo de cada spec y el orden
de comandos para levantar y probar todo el proyecto.

## Cómo ejecutar las pruebas

```bash
./mvnw test
```

## Cómo levantar la aplicación

```bash
./mvnw spring-boot:run
```

El backend habilita CORS para `http://localhost:4200`, el puerto por defecto del servidor de
desarrollo de Angular.

## Frontend

El proyecto incluye una aplicación Angular en `frontend/` que consume esta API para listar
usuarios, filtrarlos por nombre y consultar la edad máxima. Ver [`frontend/README.md`](frontend/README.md)
para su estructura y cómo levantarla.
