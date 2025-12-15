package lab13.Task3;

public class Task3 {
    public static void main(String[] args) {
        String[] addresses = {
                "Россия, Московская область, Москва, Ленина, 10, 1, 25",
                "Россия.Ленинградская область.Санкт-Петербург.Невский проспект.5.2.10",
                "Беларусь;Минская область;Минск;Победителей;15;;",
                "Казахстан-Алматинская область-Алматы-Абая-20-3-45"
        };

            System.out.println("Метод split():");
            for (String addr : addresses) {
            Address a = Address.parseWithSplit(addr, ",");
            System.out.println(a);
        }

            System.out.println("\nМетод StringTokenizer:");
            for (String addr : addresses) {
            Address a = Address.parseWithTokenizer(addr);
            System.out.println(a);
        }
    }
}
