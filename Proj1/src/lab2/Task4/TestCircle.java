package lab2.Task4;

public class TestCircle {
    public static void main(String[] args) {
        Circle circle1 = new Circle(0, 0, 5);

        System.out.println("Площадь круга: " + circle1.square());
        System.out.println("Длина окружности: " + circle1.length());

        System.out.println("Центр круга: (" + circle1.getX() + ", " + circle1.getY() + ")");

        circle1.move(3, 4);
        System.out.println("Новый центр круга после move: (" + circle1.getX() + ", " + circle1.getY() + ")");

        circle1.changeXY(1, 1);
        System.out.println("Новый центр круга после changeXY: (" + circle1.getX() + ", " + circle1.getY() + ")");

        Circle circle2 = new Circle(2, 3, 5);

        System.out.println("Круги имеют одинаковый радиус? " + circle1.compareCircle(circle2));

        Circle circle3 = new Circle(0, 0, 7);
        System.out.println("Круги имеют одинаковый радиус? " + circle1.compareCircle(circle3));
    }
}
