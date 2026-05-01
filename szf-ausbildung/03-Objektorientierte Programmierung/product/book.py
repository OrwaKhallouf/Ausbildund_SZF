from product.product import Product
from operations.store import Storage
class Book(Product):
    def __init__(self,name,price, weight,author,pages,id=None):
        super().__init__(name, price, weight,id)
        self._author = author
        self._pages = pages

    @property
    def author(self):
        return self._author
    @author.setter
    def author(self,author):
        self._author = author

    @property
    def pages(self):
        return self._pages
    @pages.setter
    def pages(self,pages):
        if pages > 5:
            self._pages = pages
        else:
            raise ValueError("Seitenanzahl darf nicht weniger als 5 sein")
    @classmethod
    def all_products_load(cls):
        dp = Storage()
        dp.connect()
        books = []
        try:
            rows = dp.query("select id,name ,price ,weight ,author ,pages from products where pages is not null")
            for row in rows:
                book = Book(id= row[0],name=row[1], price=row[2], weight=row[3], author=row[4], pages=row[5])
                books.append(book)
        finally:
            dp.disconnect()
            return books

    @classmethod
    def product_load(cls, product_id):
        dp = Storage()
        dp.connect()
        try:
            product = dp.query("select id, name, price, weight, author, pages from products where id = %s",(product_id,))
            if product:
                item = product[0]
                return Book(item[1], item[2], item[3], item[4],item[5], id=item[0])
            else:
                return None
        finally:
            dp.disconnect()
