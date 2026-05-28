public class SwitchPractice {

    public static void main(String[] args) {

        // Практика 1: типы переменной в switch
        System.out.println("Практика 1");

        // byte
        byte b = 2;
        switch (b) {
            case 1: System.out.println("byte 1"); break;
            case 2: System.out.println("byte 2"); break;
            default: System.out.println("byte default");
        }

        // short
        short s = 3;
        switch (s) {
            case 1: System.out.println("short 1"); break;
            case 2: System.out.println("short 2"); break;
            default: System.out.println("short default");
        }

        // int
        int i = 1;
        switch (i) {
            case 1: System.out.println("int 1"); break;
            case 2: System.out.println("int 2"); break;
            default: System.out.println("int default");
        }

        // char
        char c = 'A';
        switch (c) {
            case 'A': System.out.println("char A"); break;
            case 'B': System.out.println("char B"); break;
            default: System.out.println("char default");
        }

        // String (начиная с Java 7)
        String str = "hello";
        switch (str) {
            case "hello": System.out.println("String hello"); break;
            case "world": System.out.println("String world"); break;
            default: System.out.println("String default");
        }

        // enum
        Day day = Day.MONDAY;
        switch (day) {
            case MONDAY: System.out.println("Понедельник"); break;
            case FRIDAY: System.out.println("Пятница"); break;
            default: System.out.println("Другой день");
        }

        // Практика 2: отсутствие break
        System.out.println("\nПрактика 2");

        int value = 2;
        int result = 0;

        switch (value) {
            case 1:
                result = 1;
                break;
            case 2:
                result = 2;
                // break отсутствует - проваливаемся в case 3
            case 3:
                result = 3;
                break;
            default:
                result = 4;
        }

        System.out.println("result = " + result);
        // При value = 2 выполнится case 2 (result=2), 
        // потом из-за отсутствия break зайдёт в case 3 (result=3)
        // В итоге result = 3
    }

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
}