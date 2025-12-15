package lab6.Task3;

public class Far implements Convertable {

    @Override
    public double convert(double cel) {
        return cel * 1.8 + 32;
    }
}
