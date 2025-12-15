package lab6.Task1;

public class Pk implements Priceable{
    final float price = 250;

    @Override
    public float getPrice() {

        return price*2;
    }
}