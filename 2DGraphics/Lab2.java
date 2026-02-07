import javax.swing.*;
import java.awt.*;

class MyComponent extends JComponent {
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.BLUE);
        g2.fillRect(30, 30, 100, 50);

        g2.setColor(Color.RED);
        g2.fillOval(160, 30, 100, 50);

        g2.setColor(Color.BLACK);
        g2.drawLine(30, 120, 260, 120);
    }

    public Dimension getPreferredSize() {
        return new Dimension(300, 200);
    }
}

public class Lab2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Graphics");
        frame.add(new MyComponent());
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}