import uuid
from operations.validity import Validity
from operations.store import Storage
class Customer(Validity):
    def __init__(self, name, address, email, telefon, password):
        self._id = str(uuid.uuid4())                    # Konstruktor
        self.name = name
        self.address = address
        self.email = email
        self.telefon = telefon
        self.password = password
    @property
    def id(self):                                   # id getter
        return self._id
    @property
    def name(self):                                 # Name getter
        return self._name
    @name.setter
    def name(self,my_name):                         # Name setter
        if Validity.is_valide(my_name,0):
            self._name = my_name
        else:
            raise ValueError("Ungültiger Name")
    @property
    def address(self):                               # Adresse getter
        return self._address
    @address.setter
    def address(self, my_address):                   # Adresse setter
        if Validity.is_valide(my_address,1):
            self._address = my_address
        else:
            raise ValueError("Ungültiger Address\nGeben Sie bitte die Adresse in den richtigen Form ein\nStraße 11 , 1111 Ort")
    @property
    def email(self):                                 # E_Mail getter
        return self._email
    @email.setter
    def email(self, my_email):                       # E_Mail setter
        if Validity.is_valide(my_email,3):
            self._email = my_email
        else:
            raise ValueError("Ungültiger E_Mail Adresse")
    @property
    def telefon(self):                               # Telefon getter
        return self._telefon
    @telefon.setter
    def telefon(self, my_telefon):                   # Telefon setter
        if Validity.is_valide(my_telefon,2):
            self._telefon = my_telefon
        else:
            raise ValueError("Ungültige Telefonnummer")
    @property
    def password(self):                              # Password getter
        return self._password
    @password.setter
    def password(self, my_password):                 # Password setter
        self._password = my_password

    def save_customer(self,customer_type, customer_value, key):
        dp = Storage()
        dp.connect()
        try:
            if key not in ("birthday", "company_number"):
                raise ValueError("Ungültiges Feld")
            query = (f"INSERT INTO customers (id, name, address, email, telefon, password, type, {key})"
                     f"VALUES (%s, %s, %s, %s, %s, %s,%s,%s)")

            params = (self._id, self._name, self._address, self._email, self._telefon, self._password, customer_type, customer_value)
            dp.query(query, params)
        finally:
            dp.disconnect()
    @staticmethod
    def customer_load(email, password):
        dp = Storage()
        dp.connect()
        try:
            customer = dp.query(f"select * from customers where email = %s and password = %s" , (email, password))
            if customer:
                return customer[0]
            else:
                return None
        finally:
            dp.disconnect()

    def all_customer_load(self,key):
        if key not in("birthday", "company_number"):
            raise ValueError("Ungültiges Suchfeld")
        dp = Storage()
        dp.connect()
        try:
            customers = dp.query(f"select * from customers where {key} is not Null")
            if customers:
                for customer in customers:
                    print(f"{customer}\n")
        finally:
            dp.disconnect()