public class AccessModifiersDemo {

    public int publicVar = 1;
    protected int protectedVar = 2;
    int defaultVar = 3;
    private int privateVar = 4;

    public void publicMethod() {
        System.out.println("publicMethod");
    }

    protected void protectedMethod() {
        System.out.println("protectedMethod");
    }

    void defaultMethod() {
        System.out.println("defaultMethod");
    }

    private void privateMethod() {
        System.out.println("privateMethod");
    }

    public static void main(String[] args) {
        AccessModifiersDemo obj = new AccessModifiersDemo();

        // Внутри того же класса доступны все
        System.out.println(obj.publicVar);    // 1
        System.out.println(obj.protectedVar); // 2
        System.out.println(obj.defaultVar);   // 3
        System.out.println(obj.privateVar);   // 4

        obj.publicMethod();    // OK
        obj.protectedMethod(); // OK
        obj.defaultMethod();   // OK
        obj.privateMethod();   // OK
    }
}

class AnotherClassInSameFile {

    void test() {
        AccessModifiersDemo obj = new AccessModifiersDemo();

        // В том же пакете (файле) нет доступа только к private
        System.out.println(obj.publicVar);    // 1
        System.out.println(obj.protectedVar); // 2
        System.out.println(obj.defaultVar);   // 3
        // System.out.println(obj.privateVar); // Ошибка!

        obj.publicMethod();    // OK
        obj.protectedMethod(); // OK
        obj.defaultMethod();   // OK
        // obj.privateMethod(); // Ошибка!
    }
}