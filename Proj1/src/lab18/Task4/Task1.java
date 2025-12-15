package lab18.Task4;

import java.util.Scanner;

public class Task1 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        } catch (NumberFormatException e) {
            System.out.println("Invalid integer format");
        } finally {
            System.out.println("Finally block executed");
        }
    }

    public static void main(String[] args) {
        Task1 ex = new Task1();
        ex.exceptionDemo();
    }
}
/*
Если исключения нет выполняется try, затем finally.
Если исключение есть и перехвачено try прерывается, выполняется catch, затем finally.
Если исключение есть и не перехвачено try прерывается, затем finally, затем программа ломается.
Зачем нужен finally: для гарантированного выполнения кода (например, закрытие файлов, освобождение ресурсов)
 */