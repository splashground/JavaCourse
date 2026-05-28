import java.util.Date;
import java.util.Formatter;

// Практика 1: пять спецификаторов
public class FormatterDemo1 {
    public static void main(String[] args) {
        // %s - строка
        System.out.printf("Привет, %s!%n", "Анна");

        // %d - целое число
        System.out.printf("Возраст: %d лет%n", 25);

        // %f - число с плавающей точкой
        System.out.printf("Число PI: %.2f%n", 3.14159);

        // %b - логическое значение
        System.out.printf("Java это круто? %b%n", true);

        // %n - новая строка
        System.out.printf("Первая строка%nВторая строка%n");
    }
}

// Практика 2: flush()
// flush() принудительно выводит данные из буфера
// Без flush() данные могут накапливаться в буфере и не выводиться сразу
import java.io.PrintWriter;

public class FlushDemo {
    public static void main(String[] args) {
        PrintWriter pw = new PrintWriter(System.out, false);
        pw.print("Текст");  // не выводится сразу
        pw.flush();         // принудительный вывод
    }
}

// Практика 3: спецификаторы времени и даты
public class FormatterDemo2 {
    public static void main(String[] args) {
        Date date = new Date();

        // %tY - год четырёхзначный
        System.out.printf("Год: %tY%n", date);

        // %tB - полное название месяца
        System.out.printf("Месяц: %tB%n", date);

        // %tA - полное название дня недели
        System.out.printf("День: %tA%n", date);

        // %tH - час (00-23)
        System.out.printf("Час: %tH%n", date);

        // %tM - минуты
        System.out.printf("Минута: %tM%n", date);
    }
}