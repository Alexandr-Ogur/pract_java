package lab22;

public class TestCalculator {
    public static void main(String[] args) {
        System.out.println("Тестирование RPN калькулятора");

        String[][] tests = {
                {"2 3 +", "5.0", "Сложение"},
                {"10 2 /", "5.0", "Деление"},
                {"7 3 -", "4.0", "Вычитание"},
                {"2 3 * 4 5 * +", "26.0", "Сложное выражение"},
                {"2 3 ^", "8.0", "Степень"},
                {"1 +", "ОШИБКА", "Мало операндов"},
                {"5 0 /", "ОШИБКА", "Деление на ноль"},
                {"1 2 &", "ОШИБКА", "Неизвестный оператор"}
        };

        int passed = 0;
        for (String[] test : tests) {
            String expr = test[0];
            String expected = test[1];
            String description = test[2];

            try {
                double result = RPNCalculator.calculate(expr);
                boolean success = String.format("%.1f", result).equals(expected);
                System.out.printf("%-20s = %-10s [%-20s] %s%n",
                        expr, result, description,
                        success ? "✓ ПРОЙДЕН" : "✗ НЕ ПРОЙДЕН");
                if (success) passed++;
            } catch (Exception e) {
                boolean success = expected.equals("ОШИБКА");
                System.out.printf("%-20s = ОШИБКА    [%-20s] %s%n",
                        expr, description,
                        success ? "✓ ПРОЙДЕН" : "НЕ ПРОЙДЕН");
                if (success) passed++;
            }
        }
    }
}