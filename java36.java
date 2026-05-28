public class ExceptionPropagation {

    public static void main(String[] args) {
        // Исключение будет перехвачено
        try {
            methodWithCatch();
        } catch (ArithmeticException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }

        // Исключение НЕ будет перехвачено -> аварийная остановка
        methodWithoutCatch(); // ArrayIndexOutOfBoundsException
        System.out.println("Эта строка не выведется");
    }

    static void methodWithCatch() {
        int a = 10 / 0; // ArithmeticException
    }

    static void methodWithoutCatch() {
        int[] arr = new int[2];
        int x = arr[5]; // ArrayIndexOutOfBoundsException - программа упадёт
    }
}