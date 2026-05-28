// При выполнении кода произойдёт ошибка (ExceptionInInitializerError)

public class App {
    final static int START_COUNTER;
    static {
        START_COUNTER = Integer.parseInt("Y-"); // NumberFormatException
    }
    public static void main(String[] args) {
        System.out.println("Hello"); // Этот код не выполнится
    }
}

/*
Почему:
1. Статический блок выполняется при загрузке класса (до main)
2. Строка "Y-" не может быть преобразована в число
3. Возникает NumberFormatException
4. Ошибка в статическом блоке оборачивается в ExceptionInInitializerError
5. Программа аварийно завершается, "Hello" не выводится
*/