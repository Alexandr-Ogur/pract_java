package ru.mirea.lab1;

public class Task4 {
    public static void main(String[] args) {
        double sum = 0;
        int i = 1;

        // Вычисление суммы с помощью do-while
        do {
            sum += 1.0 / i;
            System.out.printf("Сумма первых %d членов: %.8f%n", i, sum);
            i++;
        } while (i <= 10);
    }
}

