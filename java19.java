public class VarargsDemo {

    public static void main(String[] args) {
        print(1, 2, 3);
        print("A", "B", "C");
        print(1, "hello", 3.14);
    }

    // Вариант 1: целые числа
    static void print(int... numbers) {
        System.out.print("int...: ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // Вариант 2: строки
    static void print(String... strings) {
        System.out.print("String...: ");
        for (String s : strings) {
            System.out.print(s + " ");
        }
        System.out.println();
    }

    // Вариант 3: объекты
    static void print(Object... objects) {
        System.out.print("Object...: ");
        for (Object o : objects) {
            System.out.print(o + " ");
        }
        System.out.println();
    }
}