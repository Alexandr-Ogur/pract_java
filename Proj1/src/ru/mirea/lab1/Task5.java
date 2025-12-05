package ru.mirea.lab1;

import java.util.Scanner;

public class Task5 {
    // функция вычисления факториала
    static int calculateFactorial(int n){
        int res = 1;
        for (int i = 1; i <=n; i ++){
            res = res*i;
        }
        return res;
    }

    public static void main(String[] args){
        System.out.print("Введите число-факториал: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(calculateFactorial(num));

    }
}
