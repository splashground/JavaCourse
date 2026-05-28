public class A {
    public static int a = 1;
    public static int b;

    public static void printVars() {
        System.out.println(a);
        System.out.println(b);
    }
}

// Варианты вызова метода printVars():

public class Main {
    public static void main(String[] args) {
        // 1. Через имя класса
        A.printVars();

        // 2. Через объект класса (не рекомендуется, но работает)
        A obj = new A();
        obj.printVars();

        // 3. Из другого статического метода того же класса
        // внутри класса A: printVars();

        // 4. Из другого класса с импортом
        // import static A.printVars; затем просто printVars();
    }
}