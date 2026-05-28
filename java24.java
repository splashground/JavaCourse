// Практика 1: перегрузка (overloading)
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Практика 2: переопределение (overriding)
class Parent {
    Number getValue() {
        return 10;
    }
}

class Child extends Parent {
    @Override
    Number getValue() { // тип возвращаемого значения должен совпадать или быть ковариантным
        return 20;
    }
}

/*
Если тип возвращаемого значения не совпадает и не является подтипом:
class Child extends Parent {
    @Override
    String getValue() { // Ошибка! String не является подтипом Number
        return "20";
    }
}
*/

// Практика 3: @Override помогает найти ошибку
class Animal {
    void makeSound() {
        System.out.println("Some sound");
    }
}

class Dog extends Animal {
    // Ошибка: опечатка в названии метода
    // @Override
    // void makeSoud() { // Без @Override компилятор пропустит, но это не переопределение
    //     System.out.println("Bark");
    // }

    // С @Override компилятор покажет ошибку, так как метода makeSoud() нет в Animal
    @Override
    void makeSound() { // Правильно
        System.out.println("Bark");
    }
}