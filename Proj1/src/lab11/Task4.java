package lab11;

import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год: ");
        int year = scanner.nextInt();
        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Введите число: ");
        int day = scanner.nextInt();
        System.out.print("Введите часы (0-23): ");
        int hour = scanner.nextInt();
        System.out.print("Введите минуты (0-59): ");
        int minute = scanner.nextInt();

        // Создание Date
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day, hour, minute, 0);
        Date date = cal.getTime();

        System.out.println("\nСозданный объект Date: " + date);
        System.out.println("Calendar: Год=" + cal.get(Calendar.YEAR) +
                ", Месяц=" + (cal.get(Calendar.MONTH) + 1) +
                ", День=" + cal.get(Calendar.DAY_OF_MONTH) +
                ", Время=" + cal.get(Calendar.HOUR_OF_DAY) + ":" +
                cal.get(Calendar.MINUTE));

        scanner.close();
    }
}
