package lab4.Task3;
import java.util.List;
import java.util.ArrayList;

public class Shop {
    public static List<Furniture> furnitureList = new ArrayList<>();
    public static void addFurniture(Furniture furniture) {
        furnitureList.add(furniture);
    }
    public static void displayAssortment() {
        for (int i = 0; i < furnitureList.size(); i++) {
            System.out.println(furnitureList.get(i));
            System.out.println(furnitureList.get(i).inf());
        }
    }
    public static void main(String[] args) {
        Chair furn = new Chair("Chair1", 10, "browm");
        addFurniture(furn);
        Table t = new Table("Table2", 15, "blue");
        addFurniture(t);
        addFurniture(new Table("Table1", 12, "Green"));
        displayAssortment();

    }

}

