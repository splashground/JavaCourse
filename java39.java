// Практика 1: try без catch и finally - нельзя!
// try {
//     int a = 10 / 0;
// }
// Ошибка компиляции: try без catch или finally

// Практика 2: try только с finally - можно!
public class TryFinallyDemo {
    public static void main(String[] args) {
        try {
            System.out.println("В try");
            int a = 10 / 0;
        } finally {
            System.out.println("В finally - выполнится всегда");
        }
        // Исключение всё равно выбросится после finally
    }
}
// Вывод:
// В try
// В finally - выполнится всегда
// Exception in thread "main" java.lang.ArithmeticException

// Практика 3: try с двумя finally - нельзя!
// try {
//     System.out.println("try");
// } finally {
//     System.out.println("finally 1");
// } finally {
//     System.out.println("finally 2");
// }
// Ошибка компиляции: может быть только один блок finally