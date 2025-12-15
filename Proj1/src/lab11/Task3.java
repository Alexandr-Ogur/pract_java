package lab11;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Task3 {
    public static void main(String[] args) {
        Student student = new Student("Иванов Иван", new Date(100, 5, 15)); // 15.06.2000

        System.out.println("Короткий формат: " + student.toString("dd.mm.yy"));
        System.out.println("Средний формат: " + student.toString("dd mmm yyyy"));
        System.out.println("Полный формат: " + student.toString("dd mmmm yyyy"));
    }
}
