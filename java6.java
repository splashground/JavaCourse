public class WrapperPractice {

    public static void main(String[] args) {

        // Практика 1: decode()
        System.out.println("Практика 1");
        Integer dec1 = Integer.decode("123");
        Integer dec2 = Integer.decode("0xFF");
        Integer dec3 = Integer.decode("0777");
        Integer dec4 = Integer.decode("-10");
        System.out.println(dec1);
        System.out.println(dec2);
        System.out.println(dec3);
        System.out.println(dec4);

        // Практика 2: создание Boolean
        System.out.println("Практика 2");
        Boolean bool1 = Boolean.valueOf(true);
        Boolean bool2 = Boolean.valueOf("true");
        Boolean bool3 = Boolean.valueOf("TRUE");
        Boolean bool4 = Boolean.valueOf("false");
        Boolean bool5 = Boolean.parseBoolean("true");
        Boolean bool6 = new Boolean(true);
        Boolean bool7 = new Boolean("true");
        Boolean bool8 = true;
        System.out.println(bool1 + " " + bool2 + " " + bool3 + " " + bool4 + " " + bool5 + " " + bool6 + " " + bool7 + " " + bool8);

        // Практика 3: NullPointerException при unboxing
        System.out.println("Практика 3");
        Integer nullInt = null;
        try {
            int value = nullInt;
        } catch (NullPointerException e) {
            System.out.println("Ошибка: nullInt == null, автораспаковка бросила NPE");
        }

        // Практика 4
        System.out.println("Практика 4");

        int i1 = 128;
        Integer a1 = i1;
        Integer b1 = i1;
        System.out.println("a1==i1 " + (a1 == i1));
        System.out.println("b1==i1 " + (b1 == i1));
        System.out.println("a1==b1 " + (a1 == b1));
        System.out.println("a1.equals(i1) -> " + a1.equals(i1));
        System.out.println("b1.equals(i1) -> " + b1.equals(i1));
        System.out.println("a1.equals(b1) -> " + a1.equals(b1));

        int i2 = 127;
        Integer a2 = i2;
        Integer b2 = i2;
        System.out.println("a2==i2 " + (a2 == i2));
        System.out.println("b2==i2 " + (b2 == i2));
        System.out.println("a2==b2 " + (a2 == b2));
        System.out.println("a2.equals(i2) -> " + a2.equals(i2));
        System.out.println("b2.equals(i2) -> " + b2.equals(i2));
        System.out.println("a2.equals(b2) -> " + a2.equals(b2));
        // Практика 4: для 128 создаются разные объекты (a1 != b1), для 127 берутся из кэша (a2 == b2). equals() всегда сравнивает значения.
    }
}