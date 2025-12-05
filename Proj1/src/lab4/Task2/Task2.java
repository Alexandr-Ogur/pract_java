package lab4.Task2;


class Task2 {
    public static void main(String[] args) {

        Person p1 = new Person();
        System.out.println("Объект p1: " + p1.fullName + ", возраст " + p1.age);

        Person p2 = new Person("Иван Петров", 25);
        System.out.println("Объект p2: " + p2.fullName + ", возраст " + p2.age);

        p1.talk();
        p2.move();
    }
}
