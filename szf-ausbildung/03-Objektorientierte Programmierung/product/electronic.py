from product.product import Product
from operations.store import Storage
class Electronic(Product):
    def __init__(self,name,price, weight,brand,warranty,id=None):
        super().__init__(name,price,weight,id)
        self._brand = brand
        self._warranty = warranty

    @property
    def brand(self):
        return self._brand
    @brand.setter
    def brand(self,brand):
        self._brand = brand

    @property
    def warranty(self):
        return self._warranty
    @warranty.setter
    def warranty(self,warranty):
        if warranty >= 0:
            self._warranty = warranty
    @classmethod
    def all_products_load(cls):
        dp = Storage()
        dp.connect()
        electronics = []
        try:
            rows = dp.query("select id, name, price, weight, brand, warranty from products where brand is not null")
            for row in rows:
                item = Electronic(id=row[0],name=row[1], price=row[2], weight=row[3],brand=row[4],warranty=row[5])
                electronics.append(item)
        finally:
            dp.disconnect()
            return electronics

    @classmethod
    def product_load(cls,product_id):
        dp = Storage()
        dp.connect()
        try:
            product = dp.query("select id, name, price, weight, brand, warranty from products where id = %s", (product_id,))
            if product:
                item = product[0]
                return Electronic(item[1], item[2], item[3], item[4], item[5], id=item[0])
            else:
                return None
        finally:
            dp.disconnect()

