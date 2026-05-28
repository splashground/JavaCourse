import java.util.Arrays;

public class ArraysPractice {

    public static void main(String[] args) {

        // Практика 1
        System.out.println("Практика 1");

        int a1[] = {1, 2, 3, 4, 5};
        int a2[] = {6, 7, 8, 9, 10};
        a1 = a2;

        System.out.println("a1[0] = " + a1[0]); // 6
        System.out.println("a2[0] = " + a2[0]); // 6

        // Объяснение: a1 теперь ссылается на тот же массив, что и a2.
        // Старый массив {1,2,3,4,5} остался без ссылки и будет удалён сборщиком мусора.

        // Практика 2: java.util.Arrays
        System.out.println("\nПрактика 2");

        int[] arr1 = {5, 2, 8, 1, 9};
        int[] arr2 = {5, 2, 8, 1, 9};
        int[] arr3 = {1, 2, 3};

        // toString - печать массива
        System.out.println("toString: " + Arrays.toString(arr1));

        // sort - сортировка
        Arrays.sort(arr1);
        System.out.println("После sort: " + Arrays.toString(arr1));

        // binarySearch - поиск (массив должен быть отсортирован)
        int index = Arrays.binarySearch(arr1, 8);
        System.out.println("binarySearch для 8: " + index);

        // equals - сравнение массивов
        System.out.println("equals arr1 и arr2: " + Arrays.equals(arr1, arr2));

        // compare - лексикографическое сравнение
        System.out.println("compare arr1 и arr3: " + Arrays.compare(arr1, arr3));
    }
}