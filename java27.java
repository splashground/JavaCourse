// Практика 1: спецификаторы доступа для внутренних классов
public class Outer {
    public class PublicInner {}
    protected class ProtectedInner {}
    class DefaultInner {}
    private class PrivateInner {}

    void test() {
        // Внутри внешнего класса доступны все
        PublicInner p = new PublicInner();
        ProtectedInner pr = new ProtectedInner();
        DefaultInner d = new DefaultInner();
        PrivateInner pri = new PrivateInner();
    }
}

class AnotherClass {
    void test() {
        Outer o = new Outer();
        Outer.PublicInner p = o.new PublicInner();   // OK
        // Outer.ProtectedInner pr = o.new ProtectedInner(); // Ошибка! другой пакет и не наследник
        // Outer.DefaultInner d = o.new DefaultInner();     // Ошибка! другой пакет
        // Outer.PrivateInner pri = o.new PrivateInner();   // Ошибка! private
    }
}

// Практика 2: внутренний класс имеет доступ ко ВСЕМ полям внешнего класса
class Outer2 {
    private int privateField = 10;
    public int publicField = 20;
    protected int protectedField = 30;
    int defaultField = 40;

    class Inner {
        void show() {
            // Доступ ко всем полям внешнего класса, даже private
            System.out.println(privateField);   // 10
            System.out.println(publicField);    // 20
            System.out.println(protectedField); // 30
            System.out.println(defaultField);   // 40
        }
    }
}

// Практика 3: внешний класс имеет доступ ко ВСЕМ полям внутреннего класса
class Outer3 {
    class Inner {
        private int privateInner = 1;
        public int publicInner = 2;
        protected int protectedInner = 3;
        int defaultInner = 4;
    }

    void test() {
        Inner in = new Inner();
        System.out.println(in.privateInner);   // 1 (доступ есть!)
        System.out.println(in.publicInner);    // 2
        System.out.println(in.protectedInner); // 3
        System.out.println(in.defaultInner);   // 4
    }
}