// Практика 1: default и static методы в интерфейсе
interface MyInterface {
    // Обычный абстрактный метод
    void abstractMethod();

    // Неабстрактный (default) метод
    default void defaultMethod() {
        System.out.println("defaultMethod из интерфейса");
    }

    // Статический метод
    static void staticMethod() {
        System.out.println("staticMethod из интерфейса");
    }
}

class MyClass implements MyInterface {
    @Override
    public void abstractMethod() {
        System.out.println("Реализация abstractMethod");
    }

    // Можно переопределить default метод (не обязательно)
    @Override
    public void defaultMethod() {
        System.out.println("Переопределённый defaultMethod");
    }
}

public class Main {
    public static void main(String[] args) {
        MyClass obj = new MyClass();

        obj.abstractMethod();      // вызов обычного метода
        obj.defaultMethod();       // вызов переопределённого default метода

        // Вызов статического метода - только через имя интерфейса
        MyInterface.staticMethod();
    }
}

// Практика 2: конфликт default методов
interface InterfaceA {
    default void commonMethod() {
        System.out.println("InterfaceA");
    }
}

interface InterfaceB {
    default void commonMethod() {
        System.out.println("InterfaceB");
    }
}

// Класс должен переопределить конфликтующий метод
class MyClass2 implements InterfaceA, InterfaceB {
    @Override
    public void commonMethod() {
        // Явно указываем, какой метод вызывать
        InterfaceA.super.commonMethod(); // вызов из InterfaceA
        InterfaceB.super.commonMethod(); // вызов из InterfaceB
        System.out.println("Своя реализация");
    }
}