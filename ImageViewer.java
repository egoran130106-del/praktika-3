// Практика 3, часть 1
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

public class ImageViewer {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Укажите путь к картинке");
            return;
        }

        ImageIcon image = new ImageIcon(args[0]);
        if (image.getIconWidth() < 0) {
            System.err.println("Не удалось открыть картинку");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Просмотр картинки");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new JScrollPane(new JLabel(image)));
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
