from product.product import Product
from operations.store import Storage
class Clothes(Product):
    def __init__(self,name,price, weight,size,color, id=None):
        super().__init__(name, price, weight,id)
        self._size = size
        self._color = color

    @property
    def size(self):
        return self._size
    @size.setter
    def size(self,size):
        self._size = size

    @property
    def color(self):
        return self._color
    @color.setter
    def color(self,color):
        self._color = color
    @classmethod
    def all_products_load(cls):
        dp = Storage()
        dp.connect()
        clothes = []
        try:
            rows = dp.query("select id, name, price, weight, size, color from products where size is not null")
            for row in rows:
                item = Clothes(id=row[0],name=row[1], price=row[2], weight=row[3],size=row[4],color=row[5])
                clothes.append(item)
        finally:
            dp.disconnect()
            return clothes
    @classmethod
    def product_load(cls,product_id):
        dp = Storage()
        dp.connect()
        try:
            product = dp.query("select id, name, price, weight, size, color from products where id = %s", (product_id,))
            if product:
                item = product[0]
                return Clothes( item[1], item[2], item[3], item[4],item[5],id=item[0])
            else:
                return None
        finally:
            dp.disconnect()
