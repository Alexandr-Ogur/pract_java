package lab13.Task4;

class Shirt {
    private String code;
    private String name;
    private String color;
    private String size;

    public Shirt(String code, String name, String color, String size) {
        this.code = code;
        this.name = name;
        this.color = color;
        this.size = size;
    }

    public static Shirt[] parseShirts(String[] shirts) {
        Shirt[] result = new Shirt[shirts.length];
        for (int i = 0; i < shirts.length; i++) {
            String[] parts = shirts[i].split(",");
            if (parts.length == 4) {
                result[i] = new Shirt(parts[0].trim(), parts[1].trim(),
                        parts[2].trim(), parts[3].trim());
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return String.format("Код: %s\nНазвание: %s\nЦвет: %s\nРазмер: %s\n",
                code, name, color, size);
    }
}
