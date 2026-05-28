public class A {
    public final int a;

    // Вариант 1: в конструкторе
    public A() {
        a = 10;
    }

    // Вариант 2: в другом конструкторе
    public A(int value) {
        a = value;
    }

    // Вариант 3: при объявлении
    // public final int a = 5;

    // Вариант 4: в блоке инициализации
    // {
    //     a = 7;
    // }
}