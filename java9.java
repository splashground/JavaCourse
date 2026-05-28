public class LoopsPractice {

    public static void main(String[] args) {

        // Практика 1: бесконечные циклы
        System.out.println("Практика 1");

        // while
        // while (true) {
        //     System.out.println("бесконечный while");
        // }

        // do-while
        // do {
        //     System.out.println("бесконечный do-while");
        // } while (true);

        // Практика 2: break и continue
        System.out.println("Практика 2");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; // пропускаем 5
            }
            if (i == 8) {
                break; // выходим на 8
            }
            System.out.print(i + " ");
        }
        // Вывод: 1 2 3 4 6 7

        System.out.println("\n");

        // for для массивов (for-each)
        System.out.println("Практика 3");

        int[] arr = {1, 3, 5, 7, 9};
        for (int elem : arr) {
            System.out.print(elem + " ");
        }
        // Вывод: 1 3 5 7 9
    }
}