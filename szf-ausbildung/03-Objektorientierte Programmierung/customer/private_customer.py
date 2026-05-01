from customer.main_customer import Customer
from operations.validity import Validity
from datetime import date, datetime

class PrivateCustomer(Customer):
    def __init__(self, name, address, email, telefon, password, birthday):  # Konstruktor
        super().__init__(name,address,email,telefon,password)               # ruft den Konstruktor der customer Klasse
        self.birthday = birthday

    @property
    def birthday(self):                                     # Geburtsdatum getter
        return self._birthday

    @birthday.setter
    def birthday(self, my_birthday):
        if isinstance(my_birthday, date):
            if Validity.is_valide_date(my_birthday):
                self._birthday = my_birthday
            else:
                raise ValueError("Geburtsdatum muss in der Vergangenheit liegen.")
        elif isinstance(my_birthday, str):
            if Validity.is_valide_date(my_birthday):
                try:
                    self._birthday = datetime.strptime(my_birthday, "%d.%m.%Y").date()
                except ValueError:
                    self._birthday = datetime.strptime(my_birthday, "%Y-%m-%d").date()
            else:
                raise ValueError("Ungültiges Datumsformat oder zukünftiges Datum.")
        else:
            raise ValueError("Geburtsdatum muss ein Datum oder gültiger String sein.")
    def customer_age(self):                                     # Funktion um, Alter zu berechnen
        today = date.today()
        age = today.year - self.birthday.year
        if (today.month, today.day) < (self.birthday.month, self.birthday.day):
            age -= 1
        return age

    def save_private_customer(self):
        birthday = self.birthday
        if isinstance(birthday,date):
            birthday = birthday.isoformat()
        super().save_customer("Private", birthday, "birthday")

    def all_private_customer_load(self):
        super().all_customer_load("birthday")