# sflex-azar

API REST desarrollada con Spring Boot 4.2.0, Java 17 y Maven.

## Estructura del proyecto

```
src/main/java/com/sflex/sflex_azar/
├── SflexAzarApplication.java   # Punto de entrada de la aplicación Spring Boot
└── ejercicioa/
    ├── Persona.java                 # Modelo inmutable (nombre, edad)
    ├── EdadInvalidaException.java   # Excepción personalizada para edades negativas
    └── ProcesadorPersonas.java      # Validación y filtrado de edades impares sobre un Map

src/test/java/com/sflex/sflex_azar/
└── ejercicioa/
    └── ProcesadorPersonasTest.java  # Pruebas unitarias JUnit 5
```

## Funcionalidad

- Procesamiento de un `Map<String, Integer>` (nombre → edad): valida que no sea nulo/vacío,
  valida que no existan edades negativas, y retorna únicamente las personas con edad impar.

## Cómo ejecutar las pruebas

```bash
./mvnw test
```

## Cómo levantar la aplicación

```bash
./mvnw spring-boot:run
```
