// Практика 1: 10 методов StringBuilder / StringBuffer
public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        // 1. append() - добавляет в конец
        sb.append(" World");
        System.out.println("append: " + sb);

        // 2. insert() - вставляет по индексу
        sb.insert(5, ",");
        System.out.println("insert: " + sb);

        // 3. delete() - удаляет от индекса до индекса
        sb.delete(5, 6);
        System.out.println("delete: " + sb);

        // 4. deleteCharAt() - удаляет символ по индексу
        sb.deleteCharAt(5);
        System.out.println("deleteCharAt: " + sb);

        // 5. replace() - заменяет часть строки
        sb.replace(6, 11, "Java");
        System.out.println("replace: " + sb);

        // 6. reverse() - переворачивает строку
        sb.reverse();
        System.out.println("reverse: " + sb);
        sb.reverse();

        // 7. charAt() - символ по индексу
        System.out.println("charAt(1): " + sb.charAt(1));

        // 8. setCharAt() - заменяет символ по индексу
        sb.setCharAt(0, 'h');
        System.out.println("setCharAt: " + sb);

        // 9. length() - длина строки
        System.out.println("length: " + sb.length());

        // 10. substring() - вырезает подстроку
        System.out.println("substring: " + sb.substring(0, 5));
    }
}

// Практика 2: преобразования между String, StringBuilder, StringBuffer
public class ConversionDemo {
    public static void main(String[] args) {
        String str = "Hello";

        // String -> StringBuilder
        StringBuilder sb = new StringBuilder(str);

        // String -> StringBuffer
        StringBuffer sbf = new StringBuffer(str);

        // StringBuilder -> String
        String fromSb = sb.toString();

        // StringBuffer -> String
        String fromSbf = sbf.toString();

        // StringBuilder -> StringBuffer
        StringBuffer fromSbToSbf = new StringBuffer(sb.toString());

        // StringBuffer -> StringBuilder
        StringBuilder fromSbfToSb = new StringBuilder(sbf.toString());

        System.out.println("Все преобразования выполнены");
    }
}