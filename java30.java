// Практика 1: встроенные аннотации

// @Override - проверяет, что метод действительно переопределяет метод суперкласса
class Parent {
    void sayHello() {}
}
class Child extends Parent {
    @Override
    void sayHello() {} // Ошибка если опечатка: sayHelo()
}

// @Deprecated - помечает элемент как устаревший
class OldClass {
    @Deprecated
    void oldMethod() {
        System.out.println("Не используйте этот метод");
    }
}
// При использовании oldMethod() появится предупреждение компиляции

// @SuppressWarnings - подавляет предупреждения компилятора
public class Main {
    @SuppressWarnings("unchecked")
    void test() {
        // Подавляет предупреждение о непроверяемом приведении типов
        java.util.List list = new java.util.ArrayList();
        list.add("text");
    }
}

// Создание собственной аннотации
import java.lang.annotation.*;

@Target(ElementType.TYPE)  // Можно применять только к классам/интерфейсам
@Retention(RetentionPolicy.RUNTIME) // Доступна во время выполнения
@interface BaseAction {
    int level();
    String name() default "default"; // значение по умолчанию
}

@BaseAction(level = 2)
public class Base {
    public void doAction() {
        Class<?> clazz = Base.class;
        BaseAction action = clazz.getAnnotation(BaseAction.class);
        if (action != null) {
            System.out.println("level = " + action.level());
            System.out.println("name = " + action.name());
        }
    }

    public static void main(String[] args) {
        new Base().doAction();
    }
}