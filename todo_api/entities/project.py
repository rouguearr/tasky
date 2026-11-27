from django.db import connection

class Project:
    def __init__(self, id, name, user_id):
        self.id = id
        self.name = name
        self.user_id = user_id

    @staticmethod
    def get_all():
        with connection.cursor() as cursor:
            cursor.execute("""
                SELECT id, name, user_id
                FROM `projects`
            """)
            rows = cursor.fetchall()

        return [
            Project(row[0], row[1], row[2])
            for row in rows
        ]

    @staticmethod
    def create(name, user_id):
        with connection.cursor() as cursor:
            cursor.execute('INSERT INTO projects(name, user_id) values(%s,%s)', [name, user_id])

    @staticmethod
    def get_by_id(id):
        with connection.cursor() as cursor:
            cursor.execute('SELECT id, name, user_id FROM projects WHERE id = %s', [id])
            row = cursor.fetchone()

        if row:
            return Project(row[0], row[1], row[2])

        return None

    @staticmethod
    def update(id, name, user_id):
        with connection.cursor() as cursor:
            cursor.execute('UPDATE projects SET name=%s, user_id=%s WHERE id = %s', [name, user_id, id])

    @staticmethod
    def delete(id):
        with connection.cursor() as cursor:
            cursor.execute('DELETE FROM projects WHERE id = %s', [id])