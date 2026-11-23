# To-Do App (Django + MySQL)

Aplicación sencilla de gestión de tareas hecha con Django y MySQL, separando la API y las vistas del frontend.

## ¿Cómo funciona?

Cuenta con 3 tablas principales en MySQL (sin sistema de login):
1. **`users`**: al entrar solo pide el nombre de usuario para crearlo o seleccionarlo.
2. **`projects`**: cada usuario puede crear sus proyectos.
3. **`tasks`**: dentro de cada proyecto se crean y gestionan sus tareas.

### Estructura básica
- `todo_project/` — Configuración general de Django.
- `todo_api/` — App para la API (`JsonResponse`) y entidades con consultas SQL (`connection.cursor()`).
- `todo_front/` — App para las vistas y templates del frontend.

---

## Requisitos
- Python 3
- Git
- MySQL

---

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

3. **Instalar las librerías:**
   ```bash
   pip install -r requirements.txt
   ```

4. **Configurar MySQL:**
   - Crea la base de datos y las 3 tablas en tu MySQL local (`users`, `projects`, `tasks`).
   - En `todo_project/settings.py`, cambia `<BaseDeDatos>`, `<Usuario>` y `<Password>` en `DATABASES` por tus datos locales de MySQL.

5. **Iniciar el servidor:**
   ```bash
   python manage.py runserver
   ```

   Abre tu navegador en `http://127.0.0.1:8000/`.
