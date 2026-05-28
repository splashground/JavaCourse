import java.io.*;

// Практика 1: чтение из файла (InputStream)
public class InputStreamDemo {
    public static void main(String[] args) throws IOException {
        // Создаём временный файл для демонстрации
        File tempFile = File.createTempFile("test", ".txt");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write("Hello".getBytes());
        }

        // Чтение через InputStream
        try (FileInputStream fis = new FileInputStream(tempFile)) {
            int data;
            while ((data = fis.read()) != -1) {
                System.out.print((char) data); // читаем побайтово
            }
        }
        tempFile.delete();
    }
}

// Практика 2: запись в файл (OutputStream)
public class OutputStreamDemo {
    public static void main(String[] args) throws IOException {
        File tempFile = File.createTempFile("output", ".txt");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(72);  // 'H'
            fos.write(101); // 'e'
            fos.write(108); // 'l'
            fos.write(108); // 'l'
            fos.write(111); // 'o'
        }
        tempFile.delete();
    }
}

// Практика 3: зачем Reader/Writer?
/*
InputStream/OutputStream - для байтов (изображения, аудио, любые файлы)
Reader/Writer - для символов (текстовые файлы, с учётом кодировки UTF-8 и т.д.)
Для текста удобнее Reader/Writer, т.к. работают с символами, а не байтами
*/

// Практика 4: AutoCloseable (try-with-resources)
public class AutoCloseableDemo {
    public static void main(String[] args) {
        // Ресурс автоматически закроется после try
        try (MyResource res = new MyResource()) {
            res.doSomething();
        } catch (Exception e) {
            System.out.println("Исключение: " + e.getMessage());
        }
    }
}

class MyResource implements AutoCloseable {
    void doSomething() {
        System.out.println("Делаем что-то");
    }

    @Override
    public void close() throws Exception {
        System.out.println("Ресурс закрыт");
    }
}