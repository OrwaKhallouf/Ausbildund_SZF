from customer.main_customer import Customer
from operations.validity import Validity
class CompanyCustomer(Customer):
    def __init__(self, name, address, email, telefon, password, company_number):  # Konstruktor
        super().__init__(name,address,email,telefon,password)   # ruft den Konstruktor der customer Klasse
        self.company_number = company_number

    @property
    def company_number(self):                                     # Firmennummer getter
        return self._company_number

    @company_number.setter
    def company_number(self, my_company_number):                  # Firmennummer setter
        if Validity.is_valide(my_company_number,4):
            self._company_number = my_company_number
        else:
            raise ValueError("Ungültiger Firmennummer")
    def save_company_customer(self):
        super().save_customer("Company",self._company_number,"company_number")

    def all_company_customer_load(self):
        super().all_customer_load("company_number")