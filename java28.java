// Вложение класса в интерфейс
interface OuterInterface {
    void method();

    class NestedClass {
        public void show() {
            System.out.println("Метод вложенного класса в интерфейсе");
        }

        public static void staticShow() {
            System.out.println("Статический метод");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Создание экземпляра вложенного класса
        OuterInterface.NestedClass obj = new OuterInterface.NestedClass();
        obj.show();

        // Вызов статического метода
        OuterInterface.NestedClass.staticShow();
    }
}