package lab8;

import java.util.Scanner;

public class One_n{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();
        printNumbers(1, n);
    }

    static void printNumbers(int current, int n) {
        if (current > n) return;
        System.out.print(current + " ");
        printNumbers(current + 1, n);
    }
}