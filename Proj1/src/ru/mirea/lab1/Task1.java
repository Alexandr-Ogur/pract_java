package ru.mirea.lab1;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Ввод массива
        System.out.print("Введите количество элементов массива: ");
        int size = sc.nextInt();

        int[] numbers = new int[size];

        System.out.println("Введите " + size + " целых чисел: ");
        for (int i = 0; i < size; i++){
            numbers[i] = sc.nextInt();
        }

        //Вычисление суммы
        int sum = 0;
        for ( int i = 0; i < size; i++){
            sum += numbers[i];
        }

        System.out.println("Сумма элементов массива = " + sum);

        //Вычисление среднеарифметического
        double sr_ar = sum / size + sum % size;
        System.out.println("Среднее арифметическое = " + sr_ar);
    }



}