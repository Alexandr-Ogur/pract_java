package Lab15;

import java.awt.*;
import java.awt.event.*;

public class Calc {
    public static void main(String[] args) {
        Frame f = new Frame("Калькулятор");

        // Поля ввода
        final TextField tf1 = new TextField();
        final TextField tf2 = new TextField();
        final TextField result = new TextField();

        tf1.setBounds(50, 50, 100, 20);
        tf2.setBounds(160, 50, 100, 20);
        result.setBounds(270, 50, 150, 20);
        result.setEditable(false);

        // Метки
        Label plus = new Label("+");
        plus.setBounds(150, 50, 10, 20);
        Label equals = new Label("=");
        equals.setBounds(260, 50, 10, 20);

        // Выпадающий список операций
        final Choice operation = new Choice();
        operation.add("+");
        operation.add("-");
        operation.add("*");
        operation.add("/");
        operation.setBounds(150, 50, 10, 20);
        operation.setVisible(false);

        // Кнопка выбора операции
        final Button opButton = new Button("+");
        opButton.setBounds(150, 50, 30, 20);

        // Кнопка вычисления
        Button calcButton = new Button("Вычислить");
        calcButton.setBounds(50, 80, 100, 30);

        // Анонимные классы для обработчиков (как в листинге 15.6)
        opButton.addActionListener(new ActionListener() {
            boolean showChoice = false;

            public void actionPerformed(ActionEvent e) {
                if (!showChoice) {
                    operation.setBounds(150, 50, 50, 100);
                    operation.setVisible(true);
                    showChoice = true;
                } else {
                    opButton.setLabel(operation.getSelectedItem());
                    operation.setVisible(false);
                    showChoice = false;
                }
            }
        });

        operation.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                opButton.setLabel(operation.getSelectedItem());
                operation.setVisible(false);
            }
        });

        calcButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(tf1.getText());
                    double num2 = Double.parseDouble(tf2.getText());
                    String op = opButton.getLabel();
                    double res = 0;

                    switch (op) {
                        case "+": res = num1 + num2; break;
                        case "-": res = num1 - num2; break;
                        case "*": res = num1 * num2; break;
                        case "/":
                            if (num2 == 0) {
                                result.setText("Ошибка: деление на 0");
                                return;
                            }
                            res = num1 / num2;
                            break;
                    }

                    result.setText(String.valueOf(res));

                } catch (Exception ex) {
                    result.setText("Ошибка ввода");
                }
            }
        });

        // Добавляем компоненты
        f.add(tf1);
        f.add(opButton);
        f.add(operation);
        f.add(tf2);
        f.add(equals);
        f.add(result);
        f.add(calcButton);

        f.setSize(450, 150);
        f.setLayout(null);
        f.setVisible(true);
    }
}