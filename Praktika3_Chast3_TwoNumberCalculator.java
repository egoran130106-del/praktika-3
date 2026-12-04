import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Praktika3_Chast3_TwoNumberCalculator extends JFrame {
    private final JTextField first = new JTextField();
    private final JTextField second = new JTextField();

    public Praktika3_Chast3_TwoNumberCalculator() {
        super("Калькулятор двух чисел");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 180);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.add(new JLabel("Первое число:"));
        panel.add(first);
        panel.add(new JLabel("Второе число:"));
        panel.add(second);

        JPanel buttons = new JPanel(new GridLayout(1, 4, 5, 0));
        for (String operation : new String[] {"+", "-", "*", "/"}) {
            JButton button = new JButton(operation);
            button.addActionListener(e -> calculate(operation));
            buttons.add(button);
        }
        panel.add(new JLabel("Операция:"));
        panel.add(buttons);
        add(panel);
    }

    private void calculate(String operation) {
        try {
            double a = Double.parseDouble(first.getText().trim());
            double b = Double.parseDouble(second.getText().trim());
            double result;
            switch (operation) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                default:
                    if (b == 0) {
                        JOptionPane.showMessageDialog(this, "На ноль делить нельзя");
                        return;
                    }
                    result = a / b;
            }
            JOptionPane.showMessageDialog(this, "Результат: " + result);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Введите два числа");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast3_TwoNumberCalculator().setVisible(true));
    }
}
