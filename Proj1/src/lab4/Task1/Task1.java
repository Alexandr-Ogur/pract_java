package lab4.Task1;
public class Task1 {
    public static void main(String[] args) {

        Season favorite = Season.summer;
        System.out.println("Моё любимое время года - " + favorite);
        System.out.println("Средняя температура = " + favorite.getTemp());
        System.out.println("Описание: " + favorite.getDescription());

        // Вывод switch
        print(favorite);


        // Все времена года
        for (Season season : Season.values()) {
            System.out.println(season);
            System.out.println(season.getTemp());
            System.out.println(season.getDescription());
        }
    }

    // Метод, принимающий enum и выводящий фразу
    public static void print(Season season) {
        switch (season) {
            case winter:
                System.out.println("Я люблю зиму"); break;
            case spring:
                System.out.println("Я люблю весну"); break;
            case summer:
                System.out.println("Я люблю лето"); break;
            case autumn:
                System.out.println("Я люблю осень"); break;
        }
    }
}


