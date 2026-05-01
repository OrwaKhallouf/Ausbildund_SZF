from datetime import datetime
from customer.private_customer import PrivateCustomer
from customer.company_customer import CompanyCustomer
from product.book import Book
from product.clothes import Clothes
from product.electronic import Electronic

class TestSystem:
    @staticmethod
    def run():
        # Test PrivateCustomer
        private_customer = PrivateCustomer("Max Mustermann", "Musterstraße 12 , 1234 Musterstadt",
                                           "max@example.com", "+431234567890", "Passwort", "01.01.1990")
        try:
            private_customer.save_private_customer()
            print(f"Alter: {private_customer.customer_age()} Jahre")
        except ValueError as error:
            print(f"Fehler beim Erstellen von PrivateCustomer: {error}")

        # Test CompanyCustomer
        company_customer = CompanyCustomer("Musterfirma GmbH", "Firmaweg 1 , 5678 Firmenstadt",
                                           "kontakt@firma.de", "+4387654321", "firmenPasswort", "123456789")
        try:
            company_customer.save_company_customer()
        except ValueError as error:
            print(f"Fehler beim Erstellen von CompanyCustomer: {error}")

        # Test Book Product
        book = Book("Python Basics", 29.99, 0.5, "Guido van Rossum", 150)
        try:
            book.add_evaluation(5)
            book.add_evaluation(4)
            print(f"Bewertungsschnitt (Book): {book.evaluations_average()}")
            book.product_load()
        except ValueError as error:
            print(f"Fehler beim Erstellen von Book: {error}")

        # Test Clothes Product
        clothes = Clothes("T-Shirt", 19.99, 0.3, "M", "Blau")
        clothes.add_evaluation(3)
        print(f"Bewertungsschnitt (Clothes): {clothes.evaluations_average()}")
        clothes.product_load()

        # Test Electronic Product
        electronic = Electronic("Smartphone", 499.99, 0.4, "TechBrand", 24)
        electronic.add_evaluation(4)
        print(f"Bewertungsschnitt (Electronic): {electronic.evaluations_average()}")
        electronic.product_load()

        # Load all customers
        print("Alle Privatkunden:")
        private_customer.all_private_customer_load()
        print("Alle Firmenkunden:")
        company_customer.all_company_customer_load()

        # Load all products
        print("Alle Bücher:")
        book.all_books_load()
        print("Alle Kleidung:")
        clothes.all_clothes_load()
        print("Alle Elektronik:")
        electronic.all_electronic_load()

        # Test Exception Handling (Invalid Email)
        try:
            customer = PrivateCustomer("Fehlerhaft", "Teststraße 1 , 0000 Fehlerstadt",
                                          "ungültigemail", "+491111111", "pw", "31.02.2020")
        except ValueError as error:
            print(f"Erwarteter Fehler: {error}")
if __name__ == "__main__":
    TestSystem.run()
