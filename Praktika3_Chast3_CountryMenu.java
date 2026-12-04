import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Praktika3_Chast3_CountryMenu extends JFrame {
    public Praktika3_Chast3_CountryMenu() {
        super("Выбор страны");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 140);
        setLocationRelativeTo(null);

        String[] countries = {"Australia", "China", "England", "Russia"};
        String[] descriptions = {
            "Австралия — столица Канберра",
            "Китай — столица Пекин",
            "Англия — столица Лондон",
            "Россия — столица Москва"
        };
        JComboBox<String> menu = new JComboBox<>(countries);
        JLabel info = new JLabel(descriptions[0]);
        menu.addActionListener(e -> info.setText(descriptions[menu.getSelectedIndex()]));

        JPanel panel = new JPanel(new BorderLayout(8, 12));
        panel.add(menu, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast3_CountryMenu().setVisible(true));
    }
}
