// Практика 1: this и super
class Parent {
    int value = 10;

    Parent() {
        System.out.println("Конструктор Parent");
    }

    void show() {
        System.out.println("Parent show");
    }
}

class Child extends Parent {
    int value = 20;

    Child() {
        super(); // вызов конструктора Parent (должен быть первым)
        System.out.println("Конструктор Child");
    }

    void show() {
        super.show();    // вызов метода Parent
        System.out.println("Child show");
        System.out.println("super.value = " + super.value); // 10
        System.out.println("this.value = " + this.value);   // 20
    }
}

/*
this - ссылка на текущий объект
super - ссылка на объект суперкласса

this() - вызов другого конструктора того же класса
super() - вызов конструктора суперкласса
*/

// Практика 2: изменение доступа при наследовании
class A {
    int a1;           // default - доступен в пакете
    public int a2;    // public - везде
    protected int a3; // protected - пакет + подклассы
    private int a4;   // private - только в классе A

    void method1() {}      // default
    public void method2() {}    // public
    protected void method3() {} // protected
    private void method4() {}   // private
}

class B extends A {
    // Наследуется: a1, a2, a3
    // Не наследуется: a4
    // Наследуется: method1, method2, method3
    // Не наследуется: method4
    // Видимость не меняется!
}

class C extends B {
    // То же самое: наследует всё, кроме private из A
    // private члены НЕ наследуются НИКОГДА
}

/*
Итог по доступу при наследовании:
- public и protected наследуются с сохранением видимости
- default наследуется только если классы в одном пакете
- private НЕ наследуются
- Видимость членов не усиливается и не ослабляется при наследовании
*/