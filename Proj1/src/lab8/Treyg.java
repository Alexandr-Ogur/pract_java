package lab8;

import java.util.Scanner;

public class Treyg {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();
        printTriangle(n, 1, 1);
    }

    // n - сколько осталось вывести, k - текущее число, count - сколько раз уже вывели k
    static void printTriangle(int n, int k, int count) {
        if (n == 0) return;
        System.out.print(k + " ");

        if (count == k) {
            printTriangle(n - 1, k + 1, 1);
        } else {
            printTriangle(n - 1, k, count + 1);
        }
    }
}
