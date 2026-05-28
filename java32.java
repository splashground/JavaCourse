// Практика 1: 10 методов класса String
public class StringMethods {
    public static void main(String[] args) {
        String s = "   Hello, World!   ";

        // 1. length() - длина строки
        System.out.println("length: " + s.length());

        // 2. charAt() - символ по индексу
        System.out.println("charAt(1): " + s.charAt(1));

        // 3. substring() - вырезает подстроку
        System.out.println("substring(3,8): " + s.substring(3, 8));

        // 4. toLowerCase() - в нижний регистр
        System.out.println("toLowerCase: " + s.toLowerCase());

        // 5. toUpperCase() - в верхний регистр
        System.out.println("toUpperCase: " + s.toUpperCase());

        // 6. trim() - убирает пробелы в начале и конце
        System.out.println("trim: '" + s.trim() + "'");

        // 7. replace() - замена символов
        System.out.println("replace 'l' with 'X': " + s.replace('l', 'X'));

        // 8. contains() - проверяет наличие подстроки
        System.out.println("contains 'World': " + s.contains("World"));

        // 9. split() - разбивает на массив
        String[] parts = s.trim().split(",");
        System.out.println("split: " + parts[0]);

        // 10. isEmpty() - проверяет пустая ли строка
        System.out.println("isEmpty: " + s.isEmpty());
    }
}

// Практика 2: StringJoiner
import java.util.StringJoiner;

public class StringJoinerDemo {
    public static void main(String[] args) {
        // С разделителем ", "
        StringJoiner joiner1 = new StringJoiner(", ");
        joiner1.add("Яблоко");
        joiner1.add("Банан");
        joiner1.add("Апельсин");
        System.out.println(joiner1); // Яблоко, Банан, Апельсин

        // С префиксом и суффиксом
        StringJoiner joiner2 = new StringJoiner(", ", "[", "]");
        joiner2.add("Красный");
        joiner2.add("Синий");
        joiner2.add("Зелёный");
        System.out.println(joiner2); // [Красный, Синий, Зелёный]
    }
}

/*
Практика 3: Три двойные кавычки (""") - текстовые блоки (Java 15+)
Позволяют писать многострочный текст без экранирования
*/
public class TextBlockDemo {
    public static void main(String[] args) {
        String json = """
            {
                "name": "Иван",
                "age": 30
            }
            """;
        System.out.println(json);
    }
}