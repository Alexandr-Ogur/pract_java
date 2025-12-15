package lab6.Task1;

public class MainTest {
    public static void main(String[] args) {
        var priceables = new Priceable[]{new Pk(), new Ysluga()};
        for (var priceable : priceables){
            System.out.println("Цена - " + priceable.getPrice() + "руб");
        }
    }
}
