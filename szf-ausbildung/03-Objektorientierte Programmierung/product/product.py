import uuid
from abc import ABC , abstractmethod

class Product(ABC):
    def __init__(self,name,price, weight, id=None):
        if id is None:
            self._id = str(uuid.uuid4())
        else:
            self._id = id
        self._name = name
        self._price = price
        self._weight = weight
        self.evaluations = []

    @property
    def id(self):
        return self._id

    @property
    def name(self):
        return self._name
    @name.setter
    def name(self,name):
        self._name = name

    @property
    def price(self):
        return self._price
    @price.setter
    def price(self,price):
        if price > 0:
            self._price = price

    @property
    def weight(self):
        return self._weight
    @weight.setter
    def weight(self, weight):
        if weight > 0:
            self._weight = weight

    def add_evaluation(self,evaluation):
        if evaluation in range(1,6):
            self.evaluations.append(evaluation)

    def evaluations_average(self):
        return sum(self.evaluations) / len(self.evaluations)

    @abstractmethod
    def all_products_load(self):
       pass
