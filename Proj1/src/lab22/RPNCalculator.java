package lab22;

import java.util.Scanner;

public class RPNCalculator {

    public static double calculate(String expr) {
        Stack stack = new Stack(100);
        String[] tokens = expr.split(" ");

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            } else {
                if (stack.size() < 2) throw new RuntimeException("Недостаточно операндов");
                double b = stack.pop(), a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/":
                        if (b == 0) throw new RuntimeException("Деление на ноль");
                        stack.push(a / b);
                        break;
                    case "^": stack.push(Math.pow(a, b)); break;
                    default: throw new RuntimeException("Неизвестный оператор: " + token);
                }
            }
        }

        if (stack.size() != 1) throw new RuntimeException("Некорректное выражение");
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("RPN Калькулятор (введите 'выход' для завершения)");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("выход")) break;
            if (input.isEmpty()) continue;

            try {
                double result = calculate(input);
                System.out.println("= " + result);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println("Программа завершена.");
        sc.close();
    }
}