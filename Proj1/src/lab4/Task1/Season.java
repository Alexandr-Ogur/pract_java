package lab4.Task1;

enum Season {

    winter(-10),
    spring(10),
    summer(25),
    autumn(5);

    private int temp;

    // Конструктор
    Season(int temp) {
        this.temp = temp;
    }

    public int getTemp() {
        return temp;
    }

    public String getDescription() {
        if (this == summer) {
            return "Теплое время года";
        }
        return "Холодное время года";
    }
}
