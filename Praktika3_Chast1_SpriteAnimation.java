import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Praktika3_Chast1_SpriteAnimation extends JFrame {
    private final ImageIcon[] frames = new ImageIcon[4];
    private int currentFrame;

    public Praktika3_Chast1_SpriteAnimation() {
        super("Анимация");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(260, 210);
        setLocationRelativeTo(null);

        BufferedImage picture = new BufferedImage(320, 80, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = picture.createGraphics();
        for (int i = 0; i < frames.length; i++) {
            g.setColor(new Color(60, 130, 220));
            g.fillOval(i * 80 + 22, 10 + Math.abs(2 - i) * 10, 36, 36);
        }
        g.dispose();

        for (int i = 0; i < frames.length; i++) {
            frames[i] = new ImageIcon(picture.getSubimage(i * 80, 0, 80, 80));
        }
        JLabel image = new JLabel(frames[0], SwingConstants.CENTER);
        add(image);

        Timer timer = new Timer(180, e -> {
            currentFrame = (currentFrame + 1) % frames.length;
            image.setIcon(frames[currentFrame]);
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast1_SpriteAnimation().setVisible(true));
    }
}
