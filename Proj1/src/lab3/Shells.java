package lab3;

public class Shells {
    public static void main(String[] args){

        double x, x1;
        x = Double.valueOf("20.7");
        System.out.println(x);
        x1 = Double.parseDouble("123.45");
        System.out.println(x1);

        Double d = 9887.654;
        System.out.println("Double = " + d );
        int in = d.intValue();
        byte by = d.byteValue();
        short sh = d.shortValue();
        long lo = d.longValue();
        float fl = d.floatValue();

        System.out.println("int = " + in );
        System.out.println("byte = " + by );
        System.out.println("short = " + sh );
        System.out.println("long = " + lo );
        System.out.println("float = " + fl );




    }
}
