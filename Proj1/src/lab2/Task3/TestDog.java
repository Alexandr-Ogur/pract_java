package lab2.Task3;

public class TestDog {
    public static void main(String[] args) {
        // Создаем объект Dog
        Dog dog = new Dog("Бим", 3);

        System.out.println("Имя собаки: " + dog.getName());
        System.out.println("Возраст собаки: " + dog.getAge());

        System.out.println("Информация о собаке:\n" + dog.toString());

        System.out.println("Возраст в 'человеческих годах': " + dog.humanAge());
        dog.setName("Рекс");
        dog.setAge(5);

        System.out.println("Новое имя собаки: " + dog.getName());
        System.out.println("Новый возраст собаки: " + dog.getAge());
        System.out.println("Возраст в 'человеческих годах' после изменения: " + dog.humanAge()); // Ожидается: 40
    }
}
