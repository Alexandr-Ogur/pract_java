package lab26;

import java.util.Stack;

public class Task1 {
    public static void invertArray(int[] arr) {
        if (arr == null || arr.length < 2) return;

        Stack<Integer> stack = new Stack<>();
        for (int num : arr) stack.push(num);
        for (int i = 0; i < arr.length; i++) arr[i] = stack.pop();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Исходный: ");
        for (int n : arr) System.out.print(n + " ");

        invertArray(arr);

        System.out.print("\nИнвертированный: ");
        for (int n : arr) System.out.print(n + " ");
    }
}