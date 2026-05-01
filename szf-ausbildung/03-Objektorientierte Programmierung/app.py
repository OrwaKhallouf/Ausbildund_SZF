from flask import Flask, render_template,request, redirect, url_for, flash, session
from customer.private_customer import PrivateCustomer
from customer.company_customer import CompanyCustomer
from customer.main_customer import Customer
from product.book import Book                                     # Notwendige Klassen und Flask Module importieren
from product.clothes import Clothes
from product.electronic import Electronic

onlineshop = Flask(__name__)                                      # Flask-App erstellen
onlineshop.secret_key = 'secret'                                  # Geheimen Schlüssel legen ( Notwendig für Sessions und Flash-Messages )
@onlineshop.route("/",methods=["GET","POST"])                # Startseite, wo Produkte angezeigt werden mit get und post
def base():
    products = []
    if request.method == "POST":
        product_type = request.form.get("product_type")
        if product_type == "Book":                                # Nach gewähltem Typ wird eine passende Produktliste geladen
            products = Book.all_products_load()
        elif product_type == "Clothes":
            products = Clothes.all_products_load()
        elif product_type == "Electronic":
            products = Electronic.all_products_load()             # render_template übergibt die Produkte an das HTML-Template zur Anzeige
    return render_template("base.html", title="Onlineshop", products=products)

@onlineshop.route("/register",methods=["GET","POST"])        # Route für die Registrierung neuer Kunden.
def register():
    if request.method == "POST":
        customer_type = request.form.get("customer_type")
        name = request.form.get("name")
        address = request.form.get("address")
        email = request.form.get("email")                         #  alle Formularfelder
        telefon = request.form.get("telefon")
        password = request.form.get("password")
        birthday = request.form.get("birthday")
        company_number = request.form.get("company_number")
        try:
            if customer_type == "private":
                customer = PrivateCustomer(name, address, email, telefon, password, birthday)
                customer.save_private_customer()
                flash("Privatkunde erfolgreich registriert!", "success")
            elif customer_type == "company":
                customer = CompanyCustomer(name, address, email, telefon, password, company_number)
                customer.save_company_customer()
                flash("Firma erfolgreich registriert!", "success")
        except Exception as error:
            flash(str(error), "danger")

        return redirect("/login")
    return render_template("register.html",title="Registrieren", css_register= "register")

@onlineshop.route("/login",methods=["GET","POST"])
def login():
    if 'user_id' in session:
        return render_template('login.html', logged_in=True)
    if request.method == "POST":
        email = request.form.get("email")
        password = request.form.get("password")
        user = Customer.customer_load(email, password)
        if user:
            session["user_id"] = user[0]
            session["name"] = user[1]
            session["email"] = user[3]
            session["type"] = user[6]
            flash("Anmeldung erfolgreich", "success")
            return redirect(url_for("base"))
        else:
            flash("Ungültige E-Mail oder Passwort", "danger")
            return redirect(url_for("login"))
    return render_template("login.html", title="Anmeldung", css_login="login")
@onlineshop.route('/logout')
def logout():
    session.clear()                                                 # Alle Sitzungsdaten löschen
    flash("Sie wurden erfolgreich abgemeldet.", "info")
    return redirect(url_for('login'))
@onlineshop.route('/shopping_cart',methods=["GET"])
def shopping_cart():
    cart_items = session.get("cart", [])
    total = sum(float(item["price"]) * item["quantity"] for item in cart_items)
    return render_template(
        "shopping_cart.html",
        title="Warenkorb",
        css_cart="shopping_cart",
        cart_items=cart_items,
        total=total
    )
@onlineshop.route('/add_to_cart', methods=['POST'])
def add_to_cart():
    if request.method == "POST":
        product_type = request.form.get("product_type")
        product_id = request.form.get("product_id")
        if "cart" not in session:
            session["cart"] = []
        cart = session["cart"]
        for item in cart:
            if item["id"] == product_id:
                item["quantity"] += 1
                session.modified = True
                break
        else:
            product = None
            if product_type == "Book":
                product = Book.product_load(product_id)
            elif product_type == "Clothes":
                product = Clothes.product_load(product_id)
            elif product_type == "Electronic":
                product = Electronic.product_load(product_id)
            if product:
                cart.append({
                    "name": product.name,
                    "price": product.price,
                    "weight": product.weight,
                    "type":product_type,
                    "id": product.id,
                    "quantity": 1
                })
                session.modified = True
    return redirect(url_for("base"))

@onlineshop.route('/remove_item', methods=['POST'])
def remove_item():
    product_id = request.form.get("product_id")
    cart = session.get("cart", [])
    for item in cart:
        if item["id"] == product_id:
            if item["quantity"] > 1:
                item["quantity"] -= 1
            else:
                cart.remove(item)
            break
    session["cart"] = cart
    session.modified = True
    return redirect(url_for('shopping_cart'))
@onlineshop.route('/empty_cart', methods=['POST'])
def empty_cart():
    session["cart"] = []
    session.modified = True
    return redirect(url_for('shopping_cart'))

if __name__ =="__main__":
    onlineshop.run(debug=True, port=9000)
