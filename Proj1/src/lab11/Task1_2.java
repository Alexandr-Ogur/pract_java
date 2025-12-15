package lab11;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Task1_2 {
    public static void main(String[] args) {
        //Для 1 задания
        String developer = "Александр";
        Date startDate = new Date(); // Дата получения задания
        System.out.println("Разработчик: " + developer);
        System.out.println("Задание получено: " + startDate);

        //Выполнение 2 задания
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.mm.yyyy");

        System.out.print("Введите дату (дд.мм.гггг): ");
        String input = scanner.nextLine();

        try {
            Date userDate = sdf.parse(input);
            Date currentDate = new Date();

            System.out.println("Текущая дата: " + sdf.format(currentDate));
            System.out.println("Введенная дата: " + sdf.format(userDate));

            if (userDate.before(currentDate)) {
                System.out.println("Введенная дата раньше текущей");
            } else if (userDate.after(currentDate)) {
                System.out.println("Введенная дата позже текущей");
            } else {
                System.out.println("Даты равны");
            }

        } catch (ParseException e) {
            System.out.println("Неверный формат даты!");
        }
        scanner.close();//Конец 2 задания

        Date endDate = new Date(); // Дата сдачи задания
        System.out.println("Задание сдано: " + endDate);
    }
}