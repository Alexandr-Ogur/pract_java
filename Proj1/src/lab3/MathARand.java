package lab3;

import java.util.Arrays;
import java.util.Random;

public class MathARand {
    public static void main(String[] args) {
        int size = 10;

        // Подход 1: генерация случайных чисел с помощью Math.random()
        double[] arrayMathRandom = new double[size];
        for (int i = 0; i < size; i++) {
            arrayMathRandom[i] = Math.random() * 100; // Числа от 0 до 100
        }
        System.out.println("Массив, созданный с Math.random():");
        printArray(arrayMathRandom);

        Arrays.sort(arrayMathRandom);
        System.out.println("Отсортированный массив, созданный с Math.random():");
        printArray(arrayMathRandom);

        // Подход 2: генерация случайных чисел с помощью класса Random
        Random random = new Random();
        double[] arrayRandomClass = new double[size];
        for (int i = 0; i < size; i++) {
            arrayRandomClass[i] = random.nextDouble() * 100; // Числа от 0 до 100
        }
        System.out.println("Массив, созданный с помощью Random:");
        printArray(arrayRandomClass);

        Arrays.sort(arrayRandomClass);
        System.out.println("Отсортированный массив, созданный с помощью Random:");
        printArray(arrayRandomClass);
    }
    private static void printArray(double[] array) {
        for (double v : array) {
            System.out.printf("%.2f ", v);
        }
        System.out.println();
    }
}