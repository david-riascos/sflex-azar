# Frontend (Angular)

Aplicación Angular que consume la API REST de usuarios del backend (`../` en este mismo
repositorio) para mostrar un listado de nombres filtrable y la edad máxima registrada.

## Tecnologías

- Angular 19 (standalone components, sin `NgModule`)
- TypeScript
- RxJS (`HttpClient`, Observables)
- SCSS + `@angular/animations` para transiciones

## Requisitos previos

El backend debe estar corriendo en `http://localhost:8080` (ver README del backend en la raíz
del repositorio), ya que este frontend consume esa API directamente.

## Estructura del proyecto

```
src/app/
├── core/
│   ├── models/
│   │   └── usuario.model.ts          # Interfaz Usuario (id, nombre, edad)
│   └── services/
│       └── usuario.service.ts        # Consume GET /usuarios y GET /usuarios/edad-maxima
│
└── features/
    └── usuarios/
        ├── usuarios-page/            # Componente contenedor: llama al servicio, mantiene el estado
        └── lista-usuarios/           # Componente presentacional: recibe datos por @Input(),
                                       # renderiza *ngFor, filtra por nombre y emite la selección
```

## Cómo levantar el proyecto

```bash
npm install
ng serve
```

La aplicación queda disponible en `http://localhost:4200`.

## Cómo ejecutar las pruebas

```bash
ng test
```
