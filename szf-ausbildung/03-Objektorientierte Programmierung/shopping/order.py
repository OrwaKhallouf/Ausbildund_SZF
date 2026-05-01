from datetime import datetime

from customer.company_customer import CompanyCustomer
from operations.store import Storage
class Order:
    def __init__(self, customer, products_with_quantity):
        self.customer = customer
        self.ordered_products = products_with_quantity  # Dict: Produkt -> Menge
        self.order_time = datetime.now()
        self.total_cost = 0.0
        self.calculate_total_cost()

    def calculate_total_cost(self):
        total = sum(product.price * qty for product, qty in self.ordered_products.items())
        if isinstance(self.customer,CompanyCustomer):
            total = total * 0.95
        self.total_cost = round(total,2)

    def create_invoice(self):
        invoice = f"Rechnung für {self.customer.name}\n"
        invoice += f"Bestelldatum: {self.order_time.strftime('%d.%m.%Y %H:%M:%S')}\n"
        invoice += "Produkte:\n"
        for product, qty in self.ordered_products.items():
            invoice += f"- {product.name}: {qty} x {product.price:.2f} EUR = {qty * product.price:.2f} EUR\n"
        invoice += f"Gesamtbetrag: {self.total_cost:.2f} EUR\n"
        return invoice

    def save_order_to_db(self):
        dp = Storage()
        dp.connect()
        try:
            # Bestellung speichern
            dp.query("insert into orders (customer_id, order_date, total_amount) values (%s, %s, %s)",
                (self.customer.id, self.order_time, self.total_cost))
            order_id = dp.cursor.lastrowid
            # Bestellpositionen speichern
            for product, qty in self.ordered_products.items():
                dp.query("insert into order_items (order_id, product_id, quantity, price) values (%s, %s, %s, %s)",
                    (order_id, product.id, qty, product.price))
        finally:
            dp.disconnect()
