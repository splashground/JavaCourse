public class OperatorsPractice {

    public static void main(String[] args) {
        
        // Практика 1
        System.out.println("Практика 1");
        
        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
        
        System.out.println(a == b);
        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a >= b);
        System.out.println(a < b);
        System.out.println(a <= b);
        
        boolean x = true;
        boolean y = false;
        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(x & y);
        System.out.println(x | y);
        System.out.println(x ^ y);
        System.out.println(!x);
        
        int bitA = 8;
        int bitB = 3;
        System.out.println(bitA >> 1);
        System.out.println(bitA << 1);
        System.out.println(bitA >>> 1);
        System.out.println(~bitA);
        
        int c = 5;
        c += 2;
        System.out.println(c);
        c -= 3;
        System.out.println(c);
        c *= 2;
        System.out.println(c);
        c /= 4;
        System.out.println(c);
        c %= 3;
        System.out.println(c);
        
        int count = 5;
        System.out.println(count++);
        System.out.println(count);
        System.out.println(count--);
        System.out.println(count);
        System.out.println(++count);
        System.out.println(--count);
        
        int age = 18;
        String status = (age >= 18) ? "Совершеннолетний" : "Несовершеннолетний";
        System.out.println(status);
        
        String hello = "Привет";
        String world = "Мир";
        String message = hello + " " + world + "!";
        System.out.println(message);
        
        String str = "Java";
        str += " здорово";
        System.out.println(str);
        
        System.out.println(10 + " лет");
        System.out.println("Значение: " + 42);
        
        // Практика 2
        System.out.println("Практика 2");
        
        Object obj = "Привет";
        System.out.println(obj instanceof String);
        
        obj = 123;
        System.out.println(obj instanceof String);
        
        Animal animal = new Dog();
        System.out.println(animal instanceof Dog);
        System.out.println(animal instanceof Animal);
        System.out.println(animal instanceof Cat);
        System.out.println(animal instanceof Pet);
        
        String nullString = null;
        System.out.println(nullString instanceof String);
        
        Animal anotherAnimal = null;
        System.out.println(anotherAnimal instanceof Dog);
    }
}

class Animal {}
class Dog extends Animal implements Pet {}
class Cat extends Animal {}
interface Pet {}