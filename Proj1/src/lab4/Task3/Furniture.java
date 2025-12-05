package lab4.Task3;

// Абстрактный класс, описывающий сущность мебель
public abstract class Furniture {
    public String name;
    public double price;
    public String color;

    // Конструктор
    public Furniture(String name, double price, String color) {
        this.name = name;
        this.price = price;
        this.color = color;
    }

    public abstract String inf(); // сборка мебели


}

class Chair extends Furniture {
    public Chair(String name, double price, String color) {
        super(name, price, color);
    }
    @Override
    public String inf() {
        return "Предназначен, чтобы сидеть";
    }

    @Override
    public String toString() {
        return "Chair: " + name + " " + price + " " + color;
    }
}


class Table extends Furniture {
    public Table(String name, double price, String color) {
        super(name, price, color);
    }
    @Override
    public String inf() {
        return "Предназначен, чтобы на нем лежади предметы";
    }

    @Override
    public String toString() {
        return "Table: " + name + " " + price + " " + color;
    }
}