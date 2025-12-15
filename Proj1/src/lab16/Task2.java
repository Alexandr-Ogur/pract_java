package lab16;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Task2 extends JFrame {
    private JTextArea textArea;

    public Task2() {
        super("редактор текста");

        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Текстовая область
        textArea = new JTextArea("Введите ваш текст ");
        textArea.setFont(new Font("Times New Roman", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Создаем меню
        JMenuBar menuBar = new JMenuBar();

        // Меню Цвет
        JMenu colorMenu = new JMenu("Цвет");

        JMenuItem blue = new JMenuItem("Синий");
        JMenuItem red = new JMenuItem("Красный");
        JMenuItem black = new JMenuItem("Черный");

        // Обработчики для цвета (анонимные классы)
        blue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setForeground(Color.BLUE);
            }
        });

        red.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setForeground(Color.RED);
            }
        });

        black.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setForeground(Color.BLACK);
            }
        });

        colorMenu.add(blue);
        colorMenu.add(red);
        colorMenu.add(black);

        // Меню Шрифт
        JMenu fontMenu = new JMenu("Шрифт");

        JMenuItem times = new JMenuItem("Times New Roman");
        JMenuItem sans = new JMenuItem("MS Sans Serif");
        JMenuItem courier = new JMenuItem("Courier New");

        // Обработчики для шрифта (анонимные классы)
        times.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Font current = textArea.getFont();
                textArea.setFont(new Font("Times New Roman", current.getStyle(), current.getSize()));
            }
        });

        sans.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Font current = textArea.getFont();
                textArea.setFont(new Font("MS Sans Serif", current.getStyle(), current.getSize()));
            }
        });

        courier.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Font current = textArea.getFont();
                textArea.setFont(new Font("Courier New", current.getStyle(), current.getSize()));
            }
        });

        fontMenu.add(times);
        fontMenu.add(sans);
        fontMenu.add(courier);

        // Добавляем меню в меню бар
        menuBar.add(colorMenu);
        menuBar.add(fontMenu);

        setJMenuBar(menuBar);

        // Кнопка сброса
        JButton resetButton = new JButton("Сбросить настройки");
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setForeground(Color.BLACK);
                textArea.setFont(new Font("Times New Roman", Font.PLAIN, 12));
            }
        });

        add(resetButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        // Используем EventQueue как в примерах из практики
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Task2();
            }
        });
    }
}