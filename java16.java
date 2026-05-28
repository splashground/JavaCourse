public class A {
    {
        System.out.println("logic (1) id= " + this.id);
    }

    static {
        System.out.println("static logic");
    }

    private int id = 1;

    public A(int id) {
        this.id = id;
        System.out.println("ctor id= " + id);
    }

    {
        System.out.println("logic (2) id= " + id);
    }
}

public class Main {
    public static void main(String[] args) {
        new A(100);
    }
}

// Вывод:
// static logic
// logic (1) id= 0
// logic (2) id= 1
// ctor id= 100

// Почему:
// 1. static блок - один раз при загрузке класса
// 2. логические блоки выполняются до конструктора в порядке записи
// 3. this.id в первом блоке ещё 0 (поле id не инициализировано)
// 4. после блоков происходит инициализация id = 1
// 5. второй блок видит id = 1
// 6. конструктор меняет id на 100