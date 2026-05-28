// Практика 1: interface без спецификатора (default)
// Доступен только внутри пакета (package-private)
interface Interface1 {
    void method();
}

// Практика 2: public interface
// Доступен везде
public interface Interface2 {
    void method();
}

// Практика 3: protected interface
// Ошибка компиляции! Интерфейс не может быть protected
// protected interface Interface3 { }

// Практика 4: private interface
// Ошибка компиляции! Интерфейс не может быть private на верхнем уровне
// private interface Interface4 { }

/*
Итог:
- Интерфейс на верхнем уровне может быть только public или default (package-private)
- protected и private допустимы только для интерфейсов, объявленных внутри класса (вложенные интерфейсы)

Пример вложенного интерфейса:
class Outer {
    private interface InnerInterface { } // OK
    protected interface InnerInterface2 { } // OK
}
*/