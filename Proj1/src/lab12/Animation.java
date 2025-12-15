package lab12;

import javax.swing.*;
import java.awt.*;

public class Animation {
    public static void main(String[] args) {
        String[] pics = {"C:\\Users\\user\\Desktop\\2 курс Моя\\Введение в алгоритмы и структуры данных систем реального времени\\Proj1\\src\\lab12\\1.jpg",
                "C:\\Users\\user\\Desktop\\2 курс Моя\\Введение в алгоритмы и структуры данных систем реального времени\\Proj1\\src\\lab12\\2.jpg"};


        JFrame f = new JFrame("Anim");
        JPanel p = new JPanel() {
            Image[] img = new Image[pics.length];
            int n = 0;
            {
                for (int i = 0; i < pics.length; i++)
                    img[i] = new ImageIcon(pics[i]).getImage();
                new Timer(200, e -> { n = (n + 1) % img.length; repaint(); }).start();
            }
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (img[n] != null) g.drawImage(img[n], 50, 50, this);
            }
        };

        f.add(p);
        f.setSize(600, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}