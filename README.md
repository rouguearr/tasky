# Tasky — To-Do App (Django + MySQL)

Aplicación web de lista de tareas hecha con Django y MySQL (sin ORM, usando `connection.cursor()` y clases en `entities/`), separando la API (`todo_api`) y el frontend (`todo_front`).

- **Diseño en Figma (vistas, flujo y colores):** [Ver en Figma](https://www.figma.com/design/7YozMLP8FOrBog6MYVFDIB/Tasky-%E2%80%94-To-Do-App--Vistas-y-Flujo-?node-id=0-1&t=n9KA7k7oTBvGwwmT-1)
- **Plan de tareas paso a paso:** [`TASKS.md`](TASKS.md)

## ¿Cómo funciona?

La base de datos definida en [`database.sql`](database.sql) cuenta con **4 tablas** en MySQL (sin contraseñas ni login):

1. **`users`**: al entrar solo pide un `username` para crearlo o entrar con uno existente.
2. **`projects`**: cada usuario crea y selecciona sus proyectos desde el header superior.
3. **`tasks`**: tareas dentro de cada proyecto (`title`, `description`, `status`, **sin checkbox**).
4. **`subtasks`**: subtareas dentro de cada tarea; estas **sí llevan checkbox** (`is_completed`).

## Requisitos

- Python 3
- MySQL
- Git
- Postman

## Instalación en local

1. **Clonar el repositorio:**
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd todoApp
   ```

2. **Crear y activar el entorno virtual:**

   En **macOS / Linux**:
   ```bash
   python3 -m venv venv
   source venv/bin/activate
   ```

   En **Windows**:
   ```bash
   python -m venv venv
   venv\Scripts\activate
   ```

3. **Instalar dependencias:**
   ```bash
   pip install -r requirements.txt
   ```

4. **Configurar MySQL:**
   - Ejecuta [`database.sql`](database.sql) en tu MySQL local para crear la base `tasky` con las 4 tablas.
   - En [`todo_project/settings.py`](todo_project/settings.py), cambia `<Usuario>` y `<Password>` en `DATABASES` por tus credenciales locales de MySQL (`NAME` ya apunta a `'tasky'`).

5. **Correr el servidor:**
   ```bash
   python manage.py runserver
   ```

   Abre `http://127.0.0.1:8000/` en tu navegador o prueba los endpoints en Postman.
