// Практика 1
public class MultiCatchDemo {

    public static void main(String[] args) {
        test("null");
        test("array");
        test("class");
    }

    static void test(String type) {
        try {
            if (type.equals("null")) {
                String s = null;
                s.length(); // NullPointerException
            }
            if (type.equals("array")) {
                int[] arr = new int[2];
                arr[5] = 10; // ArrayIndexOutOfBoundsException
            }
            if (type.equals("class")) {
                Object obj = "text";
                Integer num = (Integer) obj; // ClassCastException
            }
        }
        // Ситуация 1: несколько исключений обрабатываются одинаково
        catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Одинаковая обработка: " + e.getClass().getSimpleName());
        }
        // Ситуация 2: иерархия Ex3 < Ex2 < Ex1
        // Обрабатываем от потомка к предку!
        catch (ClassCastException e) {      // потомок
            System.out.println("ClassCastException (конкретный): " + e);
        }
        catch (RuntimeException e) {        // предок
            System.out.println("RuntimeException (общий): " + e);
        }
        catch (Exception e) {               // ещё выше
            System.out.println("Exception: " + e);
        }
    }
}

// Практика 2: final в catch
/*
final в catch(e) означает, что переменную e нельзя изменить внутри блока catch
*/
try {
    int a = 10 / 0;
} catch (final ArithmeticException e) {
    // e = new ArithmeticException(); // Ошибка! Нельзя изменить final переменную
    System.out.println(e.getMessage()); // Можно только читать
}