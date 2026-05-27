from abc import ABC, abstractmethod

class Shape(ABC):
    @abstractmethod
    def get_area(self):
        pass

class Rectangle(Shape):
    def __init__(self, width, height):
        self._width = width
        self._height = height

    def set_width(self, width):
        self._width = width

    def set_height(self, height):
        self._height = height

    def get_area(self):
        return self._width * self._height

class Square(Shape):
    def __init__(self, side):
        self._side = side

    def set_side(self, side):
        self._side = side

    def get_area(self):
        return self._side * self._side

# Функция, которая работает с любыми фигурами
def print_area(shape: Shape):
    print(f"Площадь фигуры: {shape.get_area()}")

# Теперь подстановка работает без сюрпризов
print_area(Rectangle(4, 5))  # Площадь фигуры: 20
print_area(Square(4))        # Площадь фигуры: 16 

#хоть по сути квадрат является подклассом прямоугольника, вместо наследования Square от Rectangle, можно создать абстрактный базовый класс Фигура и сделать оба класса его наследниками. в том и суть принципа подстановки Лескова