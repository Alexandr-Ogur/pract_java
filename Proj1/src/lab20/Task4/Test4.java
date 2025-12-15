package lab20.Task4;

public class Test4 {
    public static void main(String[] args){
        Integer[] intArray = {5, 2, 8, 1, 9, 3};
        MinMax<Integer> intMinMax = new MinMax<>(intArray);

        System.out.print("Массив: ");
        intMinMax.printArray();
        System.out.println("Минимальный: " + intMinMax.findMin());
        System.out.println("Максимальный: " + intMinMax.findMax());

        // Тестируем MinMax с String
        String[] strArray = {"apple", "zebra", "banana", "cherry"};
        MinMax<String> strMinMax = new MinMax<>(strArray);

        System.out.print("\nМассив строк: ");
        strMinMax.printArray();
        System.out.println("Минимальный: " + strMinMax.findMin());
        System.out.println("Максимальный: " + strMinMax.findMax());


        // Тестируем Calculator
        Integer a = 10;
        Double b = 3.5;

        System.out.println("Сумма " + a + " + " + b + " = " + Calculator.sum(a, b));
        System.out.println("Умножение " + a + " * " + b + " = " + Calculator.multiply(a, b));
        System.out.println("Деление " + a + " / " + b + " = " + Calculator.divide(a, b));
        System.out.println("Вычитание " + a + " - " + b + " = " + Calculator.subtract(a, b));

        // Другие типы
        Float f = 7.2f;
        Long l = 15L;
    }
}
