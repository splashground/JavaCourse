public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        // 1. Сравнение с самим собой
        if (this == obj) return true;

        // 2. Проверка на null
        if (obj == null) return false;

        // 3. Сравнение классов
        if (getClass() != obj.getClass()) return false;

        // 4. Приведение типа
        Person other = (Person) obj;

        // 5. Сравнение полей
        return age == other.age && (name != null ? name.equals(other.name) : other.name == null);
    }
}

/*
Соглашения для equals() (из JavaDoc Object):
1. Рефлексивность: x.equals(x) -> true
2. Симметричность: x.equals(y) == y.equals(x)
3. Транзитивность: если x.equals(y) и y.equals(z), то x.equals(z)
4. Постоянство: многократный вызов даёт одинаковый результат
5. Для x.equals(null) -> false
*/