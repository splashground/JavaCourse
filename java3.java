import java.util.Arrays;

public class Practices {

    // Практика 1
    byte classByte;
    short classShort;
    int classInt;
    long classLong;
    float classFloat;
    double classDouble;
    char classChar;
    boolean classBoolean;
    String classString;

    public void showDefaultValues() {
        System.out.println("\n=== Практика 1 ===");
        System.out.println("byte: " + classByte);
        System.out.println("short: " + classShort);
        System.out.println("int: " + classInt);
        System.out.println("long: " + classLong);
        System.out.println("float: " + classFloat);
        System.out.println("double: " + classDouble);
        System.out.println("char: [" + classChar + "]");
        System.out.println("boolean: " + classBoolean);
        System.out.println("String: " + classString);

        byte byteVal = 127;
        short shortVal = 32000;
        int intVal = 2_000_000;
        long longVal = 9_000_000_000L;
        float floatVal = 3.14f;
        double doubleVal = 3.1415926535;
        char charVal = 'A';
        boolean booleanVal = true;
        String stringVal = "Пример";

        System.out.println("byte иниц: " + byteVal);
        System.out.println("short иниц: " + shortVal);
        System.out.println("int иниц: " + intVal);
        System.out.println("long иниц: " + longVal);
        System.out.println("float иниц: " + floatVal);
        System.out.println("double иниц: " + doubleVal);
        System.out.println("char иниц: " + charVal);
        System.out.println("boolean иниц: " + booleanVal);
        System.out.println("String иниц: " + stringVal);
    }

    // Практика 2
    public void printNameUnicode() {
        System.out.println("\n=== Практика 2 ===");
        String name = "\u0410\u043D\u043D\u0430";
        System.out.println("Имя: " + name);
    }

    // Практика 3
    public void scopeTest() {
        System.out.println("\n=== Практика 3 ===");
        int a = 1;
        {
            int b = 2;
        }
        // int c = a + b; // Ошибка: b не видна
        System.out.println("b не видна вне блока");
    }

    // Практика 4
    public void stringConcatenation() {
        System.out.println("\n=== Практика 4 ===");
        String base = "Значение: ";
        System.out.println(base + 42);
        System.out.println(base + 3.14);
        System.out.println(base + true);
        System.out.println(base + new Object());
    }

    // Практика 5
    public void arithmeticPromotion() {
        System.out.println("\n=== Практика 5 ===");
        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 40L;
        float f = 5.5f;
        double d = 6.6;

        System.out.println("byte+short = int: " + (b + s));
        System.out.println("int+long = long: " + (i + l));
        System.out.println("long+float = float: " + (l + f));
        System.out.println("float+double = double: " + (f + d));
    }

    // Практика 6
    public void narrowingConversion() {
        System.out.println("\n=== Практика 6 ===");
        double pi = 3.14159;
        System.out.println("double -> int: " + (int) pi);
        System.out.println("double -> float: " + (float) pi);

        long big = 1_000_000_000_000L;
        System.out.println("long -> int: " + (int) big);
    }

    // Практика 7
    public void overflowExample() {
        System.out.println("\n=== Практика 7 ===");
        int a = 120;
        // byte b = a + 10; // ошибка
        byte c = (byte)(a + 10);
        // byte d = a + 1;   // ошибка
        System.out.println("(byte)(120+10) = " + c);
        System.out.println("130 не влезает в byte, результат -126");
    }

    // Практика 8
    public void typeInference() {
        System.out.println("\n=== Практика 8 ===");
        var intVar = 100;
        var doubleVar = 3.14;
        var stringVar = "Привет";
        var list = Arrays.asList(1, 2, 3);

        System.out.println("intVar: " + intVar);
        System.out.println("doubleVar: " + doubleVar);
        System.out.println("stringVar: " + stringVar);
        System.out.println("list: " + list);
    }

    public static void main(String[] args) {
        Practices app = new Practices();
        app.showDefaultValues();
        app.printNameUnicode();
        app.scopeTest();
        app.stringConcatenation();
        app.arithmeticPromotion();
        app.narrowingConversion();
        app.overflowExample();
        app.typeInference();
    }
}