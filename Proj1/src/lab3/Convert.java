package lab3;
import lab4.Task3.Shop;

import java.util.Formatter;


public class Convert {
    private double summaR = 100;
    private String type;
    public Convert(String type){
        Formatter formatter = new Formatter();
        if (type == "usd"){
            formatter.format("usd = %.2f%n", summaR / 78.23);
            System.out.println(formatter);
        }
        else if (type == "eur"){
            formatter.format("eur =  %.2f%n", summaR / 90.82);
            System.out.println(formatter);
        }
        else if (type == "rub"){
            formatter.format("rub =  %.2f%n", summaR);
            System.out.println(formatter);
        }
    }


}
