/**
 * Класс для демонстрации использования утилиты javadoc.
 * Содержит примеры документирования класса, полей, конструктора и методов.
 * 
 */
public class JavadocExample {
    
    /**
     * Константа, представляющая максимальное значение.
     * Используется в методе {@link #checkValue(int)}.
     * 
     */
    @Deprecated
    public static final int MAX_VALUE = 100;
    
    /**
     * Новая константа-лимит.
     * Рекомендуется использовать вместо {@value #MAX_VALUE}.
     * 
     * @see #MAX_VALUE
     */
    public static final int MAX_LIMIT = 200;
    
    /**
     * Приватное поле для хранения числа.
     */
    private int number;
    
    /**
     * Конструктор класса JavadocExample.
     * 
     * @param number начальное значение числа
     * @throws IllegalArgumentException если number отрицательный
     */
    public JavadocExample(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }
        this.number = number;
    }
    
    /**
     * Возвращает текущее значение числа.
     * 
     * @return текущее значение number
     */
    public int getNumber() {
        return number;
    }
    
    /**
     * Устанавливает новое значение числа.
     * 
     * @param number новое значение
     * @throws IllegalArgumentException если number меньше нуля
     * @see #getNumber()
     */
    public void setNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }
        this.number = number;
    }
    
    /**
     * Проверяет, не превышает ли число {@value #MAX_LIMIT}.
     * 
     * @param value проверяемое число
     * @return true, если значение меньше или равно {@value #MAX_LIMIT}
     * @deprecated Этот метод не используется в новой версии API.
     */
    @Deprecated
    public boolean checkValue(int value) {
        return value <= MAX_LIMIT;
    }
    
    /**
     * Главный метод программы.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        JavadocExample example = new JavadocExample(50);
        System.out.println("Число: " + example.getNumber());
    }
}