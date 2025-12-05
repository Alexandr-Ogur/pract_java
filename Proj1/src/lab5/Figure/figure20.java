package lab5.Figure;

import lab5.Figure.ShapesPanel;

import javax.swing.*;

public class figure20 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("20 фигур");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.add(new ShapesPanel());
        frame.setVisible(true);
    }
}