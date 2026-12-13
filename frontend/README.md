# Frontend (Angular)

Aplicación Angular que consume la API REST de usuarios del backend (`../` en este mismo
repositorio). Implementa el listado de nombres filtrable con la edad máxima (requisito base) y,
además, un panel de administración con operaciones CRUD completas sobre los usuarios.

## Tecnologías

- Angular 19 (standalone components, sin `NgModule`)
- TypeScript
- RxJS (`HttpClient`, Observables)
- Reactive Forms (`ReactiveFormsModule`)
- SCSS + `@angular/animations` para transiciones
- Jasmine + Karma (pruebas unitarias, incluidas por defecto en el CLI de Angular)

## Requisitos previos

El backend debe estar corriendo en `http://localhost:8080` **antes** de abrir el frontend, ya
que este consume esa API directamente y no tiene datos ni lógica propia. Ver el README en la
raíz del repositorio para levantarlo (`./mvnw spring-boot:run`). El backend ya tiene configurado
CORS para aceptar peticiones desde `http://localhost:4200` (puerto por defecto de `ng serve`).

## Estructura del proyecto

```
src/app/
├── core/                              # Código transversal, no específico de una pantalla
│   ├── models/
│   │   └── usuario.model.ts           # Interfaces Usuario (con id) y UsuarioRequest (sin id)
│   └── services/
│       └── usuario.service.ts         # Único punto de acceso HTTP al backend (listar, crear,
│                                       # actualizar, eliminar, obtener edad máxima)
│
└── features/usuarios/                 # Todo lo relacionado a la pantalla de usuarios
    ├── usuarios-page/                 # Componente CONTENEDOR (smart): llama a UsuarioService,
    │                                  # mantiene el estado (usuarios[], edadMaxima) y lo reparte
    │                                  # a sus hijos por @Input()/@Output()
    ├── lista-usuarios/                # Componente PRESENTACIONAL (dumb): @Input() usuarios,
    │                                  # @Output() nombreSeleccionado. Filtra por nombre
    │                                  # (case-insensitive) y muestra solo nombres, en mayúsculas
    ├── usuario-form/                  # Formulario reactivo de crear/editar (dumb): @Input()
    │                                  # usuarioEditar decide el modo; @Output() crear/actualizar/
    │                                  # cancelar
    └── usuarios-admin/                # Tabla CRUD (Editar/Eliminar) + modal de confirmación
                                        # antes de eliminar; incrusta <app-usuario-form>
```

## Capturas de la aplicación en funcionamiento

| Crear usuario | Editar usuario |
|---|---|
| ![Formulario de creación](../docs/evidencia-pruebas/ui-crear-usuario.png) | ![Formulario de edición](../docs/evidencia-pruebas/ui-editar-usuario.png) |

| Confirmación antes de eliminar |
|---|
| ![Modal de confirmación de borrado](../docs/evidencia-pruebas/ui-confirmar-eliminar.png) |

## Cómo levantar el proyecto (orden de arranque)

1. Levantar primero el backend (puerto `8080`), desde la raíz del repositorio:
   ```bash
   ./mvnw spring-boot:run
   ```
2. Instalar dependencias del frontend (solo la primera vez, o si cambia `package.json`):
   ```bash
   npm install
   ```
3. Levantar el servidor de desarrollo de Angular:
   ```bash
   ng serve
   ```
4. Abrir `http://localhost:4200` en el navegador. Si el backend no está corriendo, las llamadas
   HTTP fallarán (verás errores de red en la consola del navegador) porque este frontend no
   tiene ningún dato ni lógica de negocio propia: todo viene de la API.

## Cómo ejecutar las pruebas

```bash
ng test
```

Esto abre Karma con Chrome (modo interactivo, vuelve a correr las pruebas al guardar un archivo).
Para una sola corrida, en modo headless (como en CI):

```bash
ng test --watch=false --browsers=ChromeHeadless
```

### Qué cubren las pruebas

- `core/services/usuario.service.spec.ts`: usando `HttpClientTestingModule`, verifica que cada
  método del servicio arma la URL, el verbo HTTP (`GET`/`POST`/`PUT`/`DELETE`) y el body
  correctos, sin depender de un backend real.
- `lista-usuarios.component.spec.ts`: verifica el filtrado case-insensitive, que un filtro sin
  coincidencias devuelve una lista vacía, que `seleccionar()` emite el nombre por el `@Output()`,
  y que el DOM solo muestra nombres (nunca la edad).
- `usuario-form.component.spec.ts`: verifica las reglas de validación (nombre requerido, edad
  mínima 1), que el formulario inválido no emite nada, el cambio de modo crear/editar al recibir
  `usuarioEditar` por `@Input()` (vía `ngOnChanges`), y que `guardar()` emite `crear` o
  `actualizar` según corresponda.
- `usuarios-admin.component.spec.ts`: verifica el Title Case en la tabla, que eliminar requiere
  pasar primero por `solicitarEliminar()` (no borra de inmediato), que el modal de confirmación
  solo aparece en el DOM tras solicitarlo, y que reenvía correctamente los eventos del formulario
  hijo hacia su propio padre.
- `usuarios-page.component.spec.ts`: con `UsuarioService` mockeado (`jasmine.createSpyObj`),
  verifica que `ngOnInit()` carga el listado y la edad máxima, que seleccionar un nombre busca su
  edad en los datos ya cargados (sin una petición HTTP adicional), y que cada operación de CRUD
  vuelve a recargar los datos al completarse.
