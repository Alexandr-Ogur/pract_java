package lab4.Task2;
public class Person {

    String fullName;
    int age;
    void move() {
        System.out.println(fullName + " движется");
    }

    void talk() {
        System.out.println(fullName + " говорит");
    }

    Person() {
        this.fullName = "Неизвестно";
        this.age = 0;
    }

    Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }
}

