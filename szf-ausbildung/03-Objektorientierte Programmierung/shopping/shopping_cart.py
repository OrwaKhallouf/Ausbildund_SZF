class Shopping:
    def __init__(self, customer):
        self._customer = customer
        self.products = {}
        self._total_sum = 0.0

    def add_product(self, product, quantity=1):
        if product in self.products:
            self.products[product] += quantity
        else:
            self.products[product] = quantity
        self.calculate_total()

    def remove_product(self, product, quantity=None):
        if product in self.products:
            if quantity is None or self.products[product] <= quantity:
                del self.products[product]
            else:
                self.products[product] -= quantity
            self.calculate_total()

    def empty_cart(self):
        self.products.clear()
        self._total_sum = 0.0

    def calculate_total(self):
        self._total_sum = sum(product.price * qty for product, qty in self.products.items())
