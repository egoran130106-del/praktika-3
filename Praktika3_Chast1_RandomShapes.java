import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Praktika3_Chast1_RandomShapes extends JPanel {
    private final List<Shape> shapes = new ArrayList<>();

    public Praktika3_Chast1_RandomShapes() {
        Random random = new Random();
        for (int i = 0; i < 20; i++) {
            int x = random.nextInt(580);
            int y = random.nextInt(330);
            int size = 25 + random.nextInt(50);
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            if (random.nextBoolean()) {
                shapes.add(new OvalShape(x, y, size, color));
            } else {
                shapes.add(new RectangleShape(x, y, size, color));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    private static abstract class Shape {
        protected final int x;
        protected final int y;
        protected final int size;
        protected final Color color;

        Shape(int x, int y, int size, Color color) {
            this.x = x;
            this.y = y;
            this.size = size;
            this.color = color;
        }

        abstract void draw(Graphics2D g);
    }

    private static class OvalShape extends Shape {
        OvalShape(int x, int y, int size, Color color) {
            super(x, y, size, color);
        }

        void draw(Graphics2D g) {
            g.setColor(color);
            g.fillOval(x, y, size, size);
        }
    }

    private static class RectangleShape extends Shape {
        RectangleShape(int x, int y, int size, Color color) {
            super(x, y, size, color);
        }

        void draw(Graphics2D g) {
            g.setColor(color);
            g.fillRect(x, y, size, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Случайные фигуры");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 460);
            frame.setLocationRelativeTo(null);
            frame.add(new Praktika3_Chast1_RandomShapes());
            frame.setVisible(true);
        });
    }
}
