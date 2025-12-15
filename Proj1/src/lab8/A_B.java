package lab8;

import java.util.Scanner;

public class A_B {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите A: ");
        int a = scanner.nextInt();
        System.out.print("Введите B: ");
        int b = scanner.nextInt();

        if (a <= b) {
            printAscending(a, b);
        } else {
            printDescending(a, b);
        }
    }

    // в порядке возрастания
    static void printAscending(int current, int end) {
        if (current > end) return;
        System.out.print(current + " ");
        printAscending(current + 1, end);
    }

    // в порядке убывания
    static void printDescending(int current, int end) {
        if (current < end) return;
        System.out.print(current + " ");
        printDescending(current - 1, end);
    }
}
