// Собственный класс исключения
class MyCustomException extends Exception {

    // Конструктор без параметров
    public MyCustomException() {
        super();
    }

    // Конструктор с сообщением
    public MyCustomException(String message) {
        super(message);
    }

    // Конструктор с сообщением и причиной
    public MyCustomException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Использование
public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            validateAge(15);
        } catch (MyCustomException e) {
            System.out.println("Поймано: " + e.getMessage());
        }
    }

    static void validateAge(int age) throws MyCustomException {
        if (age < 18) {
            throw new MyCustomException("Возраст " + age + " меньше 18");
        }
    }
}