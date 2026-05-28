// Практика 1: три варианта использования super
class Parent {
    int field = 10;

    Parent() {
        System.out.println("Конструктор Parent");
    }

    Parent(int x) {
        System.out.println("Конструктор Parent с параметром: " + x);
    }

    void method() {
        System.out.println("Метод Parent");
    }
}

class Child extends Parent {
    int field = 20;

    Child() {
        super(); // 1. вызов конструктора суперкласса
        System.out.println("Конструктор Child");
    }

    Child(int x) {
        super(x); // вызов параметризованного конструктора
    }

    void method() {
        System.out.println("super.field = " + super.field); // 2. доступ к полю суперкласса
        System.out.println("this.field = " + this.field);

        super.method(); // 3. доступ к методу суперкласса
        System.out.println("Метод Child");
    }
}

// Практика 2: если в B нет method() и a, то ищется в A
class A {
    int a = 5;
    void method() {
        System.out.println("method() из A");
    }
}

class B extends A {
    // нет method() и a
}

class C extends B {
    void method() {
        int a = super.a;   // super идёт в B, не находит, идёт в A -> 5
        super.method();    // super идёт в B, не находит, идёт в A -> "method() из A"
        System.out.println("method() из C");
    }
}
// Всё работает! super поднимается по цепочке наследования до A

// Практика 3: рефакторинг с this()
class A {
    int a;
    int b;
    int c;
    int z;

    public A() {
        this(0, 0, 0); // вызов конструктора с 3 параметрами
    }

    public A(int a) {
        this(a, 0, 0);
    }

    public A(int a, int b) {
        this(a, b, 0);
    }

    public A(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.z = 1;
    }
}