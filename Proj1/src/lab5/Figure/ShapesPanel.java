package lab5.Figure;

import lab5.Figure.Circle;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

class ShapesPanel extends JPanel {
    private Random random = new Random();
    private lab5.Figure.Shape[] shapes = new lab5.Figure.Shape[20];

    public ShapesPanel() {
        setBackground(Color.WHITE);
        for (int i = 0; i < 20; i++) {
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            int x = random.nextInt(500);
            int y = random.nextInt(400);

            if (random.nextBoolean()) {
                shapes[i] = new Circle(color, x, y, 10 + random.nextInt(40));
            } else {
                shapes[i] = new lab5.Figure.Rectangle(color, x, y, 20 + random.nextInt(60), 20 + random.nextInt(60));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (lab5.Figure.Shape shape : shapes) {
            if (shape != null) {
                shape.draw(g);
            }
        }
    }
}
