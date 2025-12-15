package lab13.Task3;

import java.util.StringTokenizer;

class Address {
    private String country;
    private String region;
    private String city;
    private String street;
    private String house;
    private String building;
    private String apartment;

    public static Address parseWithSplit(String address, String delimiter) {
        Address addr = new Address();
        String[] parts = address.split(delimiter);

        if (parts.length >= 7) {
            addr.country = parts[0].trim();
            addr.region = parts[1].trim();
            addr.city = parts[2].trim();
            addr.street = parts[3].trim();
            addr.house = parts[4].trim();
            addr.building = parts[5].trim();
            addr.apartment = parts[6].trim();
        }
        return addr;
    }

    public static Address parseWithTokenizer(String address) {
        Address addr = new Address();
        StringTokenizer tokenizer = new StringTokenizer(address, ",.;-");

        if (tokenizer.countTokens() >= 7) {
            addr.country = tokenizer.nextToken().trim();
            addr.region = tokenizer.nextToken().trim();
            addr.city = tokenizer.nextToken().trim();
            addr.street = tokenizer.nextToken().trim();
            addr.house = tokenizer.nextToken().trim();
            addr.building = tokenizer.nextToken().trim();
            addr.apartment = tokenizer.nextToken().trim();
        }
        return addr;
    }

    @Override
    public String toString() {
        return String.format("Страна: %s, Регион: %s, Город: %s, Улица: %s, Дом: %s, Корпус: %s, Квартира: %s",
                country, region, city, street, house, building, apartment);
    }
}
