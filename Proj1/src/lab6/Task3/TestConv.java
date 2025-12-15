package lab6.Task3;

public class TestConv {
    public static void main(String[] args) {
        var cel = 30;
        var toKelvin = new Kel();
        var toFahrenheit = new Far();

        System.out.println(cel);
        System.out.println(toKelvin.convert(cel));
        System.out.println(toFahrenheit.convert(cel));
    }
}
