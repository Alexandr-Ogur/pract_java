package ru.mirea.lab1;

import java.util.Scanner;

public class Task2 {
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
        int i = 0;
        do{
            sum += numbers[i];
            i++;
        }while (i < size);

        System.out.println("Сумма элементов массива = " + sum);

        // Поиск min и max с помощью do while
        int max = numbers[0];
        int min = numbers[0];
        i = 1;

        do {
            if (numbers[i] > max) max = numbers[i];
            if (numbers[i] < min) min = numbers[i];
            i++;
        } while (i < size);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);
    }



}