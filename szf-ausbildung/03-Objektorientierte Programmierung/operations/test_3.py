from operations.store import Storage
from customer.private_customer import PrivateCustomer
from product.electronic import Electronic
from shopping.order import Order
from shopping.shopping_cart import Shopping
from datetime import date

db = Storage()
db.connect()
row_product = db.query("select id, name, price, weight, brand, warranty from products where name ='Samsung Galaxy S24'")
row_customer = db.query("select id, name, address, email, telefon, password, type, birthday from customers where name ='Max Mustermann'")
print(row_product)
print(row_customer)
db.disconnect()
row_product = row_product[0]
row_customer = row_customer[0]
produkt = Electronic(name=row_product[1],price=float(row_product[2]),
                     weight=float(row_product[3]),brand=row_product[4],warranty=int(row_product[5]))
produkt._id = row_product[0]
customer = PrivateCustomer(name=row_customer[1],address=row_customer[2],email=row_customer[3],
                           telefon=row_customer[4],password=row_customer[5],birthday=row_customer[7])
customer._id = row_customer[0]
# Warenkorb und Bestellung testen
cart = Shopping(customer)
cart.add_product(produkt, 2)
print("Warenkorb:", cart.products)
print("Summe:", Shopping.calculate_total)

order = Order(customer, cart.products)
print(order.create_invoice())
#order.save_order_to_db()
db.connect()
order = db.query("select* from orders")
print(order)
order_items = db.query("select* from order_items")
