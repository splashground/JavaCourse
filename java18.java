import java.util.List;
import java.util.ArrayList;

public class GenericsDemo {

    public static void main(String[] args) {

        // Практика 1: instanceof с generics
        System.out.println("Практика 1");

        Wrapper<String> strWrapper = new Wrapper<>();
        Wrapper<Integer> intWrapper = new Wrapper<>();

        System.out.println(strWrapper instanceof Wrapper);        // true
        System.out.println(intWrapper instanceof Wrapper);        // true
        // Нельзя: strWrapper instanceof Wrapper<String>

        // Практика 2: <? extends T> и <? super T>
        System.out.println("\nПрактика 2");

        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.1, 2.2);
        List<Number> numbers = List.of(1, 2.2, 3);

        printNumbers(ints);   // OK
        printNumbers(doubles); // OK

        addNumber(numbers);   // OK
        // addNumber(ints);   // Ошибка!
    }

    // <? extends T> - можем читать объекты как T, но не можем добавлять
    static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
        // list.add(10); // Ошибка!
    }

    // <? super T> - можем добавлять объекты типа T, но читаем как Object
    static void addNumber(List<? super Integer> list) {
        list.add(10);      // OK
        list.add(20);      // OK
        // Integer i = list.get(0); // Ошибка!
        Object obj = list.get(0); // OK
    }
}

class Wrapper<T> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

// Для чего нужны:
// <? extends T> - producer (читаем данные из коллекции)
// <? super T>   - consumer (кладём данные в коллекцию)
// PECS правило: Producer Extends, Consumer Super