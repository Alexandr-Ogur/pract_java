package lab13.Task2;

public class Task2 {
    public static void main(String[] args) {
        Person[] persons = {
                new Person("Иванов", "Иван", "Иванович"),
                new Person("Петров", "Петр", null),
                new Person("Сидорова", null, "Сергеевна")
        };
            for (Person p : persons) System.out.println(p.getFullName());
        }
}
