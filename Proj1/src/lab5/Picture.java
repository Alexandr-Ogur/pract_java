package lab5;
import javax.swing.*;

public class Picture {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите путь к картинке в аргументах командной строки");
            return;
        }

        JFrame frame = new JFrame("Image Viewer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);

        JLabel label = new JLabel();
        label.setHorizontalAlignment(JLabel.CENTER);

        ImageIcon icon = new ImageIcon(args[0]);
        if (icon.getIconWidth() == -1) {
            label.setText("Не удалось загрузить картинку: " + args[0]);
        } else {
            label.setIcon(icon);
        }

        frame.add(label);
        frame.setVisible(true);
    }
}