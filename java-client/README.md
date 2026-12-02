# Cliente Java de Tasky

Este módulo contiene la conexión HTTP para que una futura interfaz Swing pueda consumir la API Django. No incluye ventanas ni componentes visuales.

## Requisitos

- Java 17 o posterior
- Maven
- El servidor Django disponible en `http://127.0.0.1:8000/`

Desde esta carpeta, compila con:

```text
mvn compile
```

La URL base predeterminada es `http://127.0.0.1:8000/`. Para usar otra, pasa una URI al constructor:

```text
new TaskyApiClient(URI.create("http://127.0.0.1:8000/"));
```

La clase `TaskyApiClient` usa `HttpClient` de Java y devuelve errores de red o respuestas HTTP fallidas como `IOException`. Sus métodos cubren usuarios, proyectos y tareas; los métodos de escritura envían JSON por `POST`, tal como espera la API actual.

## Consideraciones de la API actual

- `project_id` en las respuestas de tareas contiene el nombre del proyecto, no su ID.
- `user_id` en las respuestas de proyectos contiene el nombre del usuario.
- La creación de proyectos y tareas no devuelve un ID generado. Después de crear, la interfaz debe volver a consultar la lista.
- La API no tiene autenticación con contraseña; el ingreso existente se basa solo en el nombre de usuario.

El cliente refleja esos formatos actuales para no modificar el backend ni romper el cliente web existente. Si dos proyectos tienen el mismo nombre, la API actual no permite distinguir sus tareas por el campo `project_id` devuelto.
