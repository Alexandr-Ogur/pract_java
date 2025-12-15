package lab6.Task4;

public class NameableTest {
    public static void main(String[] args) {
        Nameable car = new Car();
        Nameable planet = new Planet();
        System.out.println(planet.getName());
        System.out.println(car.getName());
    }
}
