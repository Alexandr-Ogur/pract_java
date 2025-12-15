package Lab15;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame {
    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {
        super("Calculator");

        // Настройка окна
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Поле вывода
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

        // Кнопки как на картинке
        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", ".", "=", "+"}
        };

        // Создаем кнопки
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                String text = buttons[row][col];
                JButton button = new JButton(text);
                button.setFont(new Font("Arial", Font.BOLD, 18));
                button.addActionListener(new ButtonClickListener());
                buttonPanel.add(button);
            }
        }

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Обработчик нажатий кнопок
    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.charAt(0) >= '0' && command.charAt(0) <= '9') {
                // Цифры
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(command);
                    startNewNumber = false;
                } else {
                    display.setText(display.getText() + command);
                }
            } else if (command.equals(".")) {
                // Точка
                if (startNewNumber) {
                    display.setText("0.");
                    startNewNumber = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else if (command.equals("=")) {
                // Вычисление результата
                calculate();
                operator = "";
                startNewNumber = true;
            } else {
                // Операторы (+, -, *, /)
                if (!operator.isEmpty()) {
                    calculate();
                }
                try {
                    firstNumber = Double.parseDouble(display.getText());
                    operator = command;
                    startNewNumber = true;
                } catch (NumberFormatException ex) {
                    display.setText("Error");
                    startNewNumber = true;
                }
            }
        }
    }

    // Метод для вычислений
    private void calculate() {
        try {
            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        display.setText("Error");
                        startNewNumber = true;
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
                default:
                    return;
            }

            // Если результат целый, показываем без .0
            if (result == (int)result) {
                display.setText(String.valueOf((int)result));
            } else {
                // Ограничиваем количество знаков после запятой
                display.setText(String.format("%.6f", result).replaceAll("0*$", "").replaceAll("\\.$", ""));
            }
        } catch (Exception e) {
            display.setText("Error");
            startNewNumber = true;
        }
    }

    public static void main(String[] args) {
        // Запускаем в потоке обработки событий
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}