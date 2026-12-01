from django.db import connection

class User:
    def __init__(self, id, username):
        self.id = id
        self.username = username



    @staticmethod
    def get_by_username(username):
        with connection.cursor() as cursor:
            cursor.execute('SELECT id, username FROM users WHERE username = %s', [username])
            row = cursor.fetchone()

        if row:
            return User(row[0], row[1])

        return None

    @staticmethod
    def get_all():
        with connection.cursor() as cursor:
            cursor.execute("""
                SELECT id, username
                FROM `users`
            """)
            rows = cursor.fetchall()

        return [
            User(row[0], row[1])
            for row in rows
        ]

    @staticmethod
    def create(username):
        with connection.cursor() as cursor:
            cursor.execute('INSERT INTO users(username) values(%s)', [username])
            return cursor.lastrowid

    @staticmethod
    def get_by_id(id):
        with connection.cursor() as cursor:
            cursor.execute('SELECT id, username FROM users WHERE id = %s', [id])
            row = cursor.fetchone()

        if row:
            return User(row[0], row[1])

        return None

    @staticmethod
    def update(id, username):
        with connection.cursor() as cursor:
            cursor.execute('UPDATE users SET username=%s WHERE id = %s', [username, id])

    @staticmethod
    def delete(id):
        with connection.cursor() as cursor:
            cursor.execute('DELETE FROM users WHERE id = %s', [id])