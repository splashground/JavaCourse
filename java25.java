class A {
    static void method() {
        System.out.println("A");
    }
}

class B extends A {
    static void method() {
        System.out.println("B");
    }
}

public class Main {
    public static void main(String[] args) {
        A obj = new B();
        obj.method(); // Выведет "A", а не "B"
        // Потому что метод привязан к классу A на этапе компиляции
    }
}