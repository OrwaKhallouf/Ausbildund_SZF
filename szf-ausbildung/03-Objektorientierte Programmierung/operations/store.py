import pymysql
class Storage:
    def __init__(self):
        self.connection = None
        self.cursor = None

    def connect(self):
        try:
            self.connection = pymysql.connect(
                host='localhost',
                user='root',
                password='Khallouf6466',
                database='onlineshop'
            )
            self.cursor = self.connection.cursor()
            print("Verbindung erfolgreich hergestellt.")
        except pymysql.MySQLError as error:
            print(f"Verbindungsfehler: {error}")

    def disconnect(self):
        if self.cursor:
            self.cursor.close()
        if self.connection:
            self.connection.close()

    def query(self, command, params=None):
        try:
            self.cursor.execute(command, params or ())
            if command.strip().lower().startswith("select"):
                result = self.cursor.fetchall()
                return result
            else:
                self.connection.commit()
                return None
        except pymysql.MySQLError as error:
            print(f"Fehler bei der SQL-Abfrage: {error}")
            self.connection.rollback()
            return None
