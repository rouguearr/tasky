from django.db import connection

class Task:
    def __init__(self, id, title, description, status, project_id):
        self.id = id
        self.title = title
        self.description = description
        self.status = status
        self.project_id = project_id

    @staticmethod
    def get_all():
        with connection.cursor() as cursor:
            cursor.execute("""
                SELECT t.id, t.title, t.description, t.status, p.name
                FROM `tasks` t
                INNER JOIN projects p ON t.project_id = p.id
            """)
            rows = cursor.fetchall()

        return [
            Task(row[0], row[1], row[2], row[3], row[4])
            for row in rows
        ]

    @staticmethod
    def create(title, description, project_id):
        with connection.cursor() as cursor:
            cursor.execute('INSERT INTO tasks(title, description, project_id) values(%s,%s,%s)', [title, description, project_id])

    @staticmethod
    def get_by_id(id):
        with connection.cursor() as cursor:
            cursor.execute('SELECT t.id, t.title, t.description, t.status, p.name FROM `tasks` t INNER JOIN projects p ON t.project_id = p.id WHERE t.id = %s', [id])
            row = cursor.fetchone()

        if row:
            return Task(row[0], row[1], row[2], row[3], row[4])

        return None

    @staticmethod
    def update(id, title, description, status, project_id):
        with connection.cursor() as cursor:
            cursor.execute('UPDATE tasks SET title=%s, description=%s, status=%s, project_id=%s WHERE id = %s', [title, description, status, project_id, id])

    @staticmethod
    def delete(id):
        with connection.cursor() as cursor:
            cursor.execute('DELETE FROM tasks WHERE id = %s', [id])