// Практика 1: final метод нельзя переопределить
class Parent {
    public void normalMethod() {
        System.out.println("Обычный метод");
    }

    public final void finalMethod() {
        System.out.println("final метод");
    }
}

class Child extends Parent {
    // OK - обычный метод можно переопределить
    @Override
    public void normalMethod() {
        System.out.println("Переопределённый метод");
    }

    // Ошибка! Нельзя переопределить final метод
    // @Override
    // public void finalMethod() {
    //     System.out.println("Попытка переопределить");
    // }
}

// Практика 2: final класс нельзя расширить
final class FinalClass {
    void someMethod() {
        System.out.println("Метод final класса");
    }
}

// Ошибка! Нельзя наследоваться от final класса
// class ExtendedClass extends FinalClass {
// }