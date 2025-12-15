package lab7.Task2;

public class MathTest {
    public static void main(String[] args) {
        var math = new MathFunc();
        System.out.println(math.pow(3, 3));
        System.out.println(math.absComplex(14, 4));
        System.out.println(MathCalculatable.MathPI());
    }
}