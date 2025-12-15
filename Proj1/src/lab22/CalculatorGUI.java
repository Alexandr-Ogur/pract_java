package lab22;

import javax.swing.*;
import java.awt.*;

public class CalculatorGUI {
    private JTextField display = new JTextField();

    public CalculatorGUI() {
        JFrame frame = new JFrame("RPN Калькулятор");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 350); // Уменьшил высоту

        display.setFont(new Font("Arial", Font.PLAIN, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        // Изменил GridLayout на 4 строки вместо 5
        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
                "7", "8", "9", "+",
                "4", "5", "6", "-",
                "1", "2", "3", "*",
                "0", ".", "=", "/"
                // Убрал последнюю строку: "Пробел", "C", "^", "Выход"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.addActionListener(e -> handleButton(text));
            panel.add(btn);
        }

        frame.add(panel);
        frame.setVisible(true);
    }

    private void handleButton(String text) {
        switch (text) {
            case "=":
                try {
                    double result = RPNCalculator.calculate(display.getText());
                    display.setText(String.valueOf(result));
                } catch (Exception e) {
                    display.setText("Ошибка: " + e.getMessage());
                }
                break;
            default:
                // Для операторов добавляем пробелы
                if (text.equals("+") || text.equals("-") || text.equals("*") || text.equals("/")) {
                    display.setText(display.getText() + " " + text + " ");
                } else {
                    display.setText(display.getText() + text);
                }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorGUI::new);
    }
}