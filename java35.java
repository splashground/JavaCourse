// Практика 1: назначение классов исключений
/*
Error - критические системные ошибки (не нужно обрабатывать)
Exception - ошибки, которые можно обработать
RuntimeException - ошибки времени выполнения (unchecked)
*/

// Практика 2: примеры исключений
public class ExceptionsDemo {

    public static void main(String[] args) {

        // ArithmeticException - деление на ноль
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        // ArrayIndexOutOfBoundsException - выход за границы массива
        try {
            int[] arr = new int[3];
            int x = arr[5];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // IllegalArgumentException - неверный аргумент
        try {
            setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // ClassCastException - неверное приведение типов
        try {
            Object obj = "String";
            Integer num = (Integer) obj;
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        // NullPointerException - обращение к null
        try {
            String str = null;
            int len = str.length();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }

    static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
    }
}