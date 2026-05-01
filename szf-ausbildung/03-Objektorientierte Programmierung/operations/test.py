from ..operations.validity import Validity
from ..customer.main_customer import Customer
from ..customer.private_customer import PrivateCustomer
from ..customer.company_customer import CompanyCustomer
def test_validity():
    validity_list = ["Name","Adresse","Telefonnummer","E_Mail Adresse"]
    my_list = []
    i = 0
    while i < 4:
        value = input(f"Geben Sie bitte eine {validity_list[i]} ein\n")
        if Validity.is_valide(value,i):
            my_list.append(value)
            i += 1
            continue
    name = my_list[0]
    address = my_list[1]
    telefon = my_list[2]
    email = my_list[3]
    password = input("Geben Sie bitte Passwort ein\n")
    return name,address,telefon,email,password

def test_customer():
    name, address, telefon, email,password = test_validity()
    customer = Customer(name,address,email,telefon,password)
    print("Name:",customer.name)
    print("Adresse:",customer.address)
    print("E_Mail:",customer.email)
    customer.email = input("Geben Sie bitte eine E-Mail Adresse ein\n")
    print("E_Mail:",customer.email)

def test_private_customer():
    name, address, telefon, email, password = test_validity()
    while True:
        birthday = input("Geben Sie bitte ein Geburtsdatum ein\n")
        if Validity.is_valide_date(birthday):
            private_customer = PrivateCustomer(name, address, email, telefon, password,birthday)
            break
    print("Name:", private_customer.name)
    print("Adresse:", private_customer.address)
    print("E_Mail:", private_customer.email)
    private_customer.email = input("Geben Sie bitte eine E-Mail Adresse ein\n")
    print("E_Mail:", private_customer.email)

def test_company_customer():
    name, address, telefon, email, password = test_validity()
    while True:
        company_number = input("Geben Sie bitte ein Firmennummer ein\n")
        if Validity.is_valide(company_number,4):
            company_customer = CompanyCustomer(name, address, email, telefon, password, company_number)
            break
    print("Name:", company_customer.name)
    print("Adresse:", company_customer.address)
    print("E_Mail:", company_customer.email)
    company_customer.email = input("Geben Sie bitte eine E-Mail Adresse ein\n")
    print("E_Mail:", company_customer.email)
test_customer()
