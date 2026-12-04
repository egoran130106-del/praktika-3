import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Praktika3_Chast3_ButtonCalculator extends JFrame {
    private final JTextField display = new JTextField("0");
    private double first;
    private String operation = "";
    private boolean newNumber = true;

    public Praktika3_Chast3_ButtonCalculator() {
        super("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 280);
        setLocationRelativeTo(null);

        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("SansSerif", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] keys = {"7", "8", "9", "/", "4", "5", "6", "*",
                         "1", "2", "3", "-", "0", ".", "=", "+"};
        for (String key : keys) {
            JButton button = new JButton(key);
            button.addActionListener(e -> press(key));
            panel.add(button);
        }
        add(panel, BorderLayout.CENTER);
    }

    private void press(String key) {
        if (key.matches("[0-9]")) {
            if (newNumber || display.getText().equals("0") || display.getText().equals("Ошибка")) {
                display.setText(key);
            } else {
                display.setText(display.getText() + key);
            }
            newNumber = false;
        } else if (key.equals(".")) {
            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else {
            if (!operation.isEmpty() && !newNumber) {
                double second = Double.parseDouble(display.getText());
                if (operation.equals("/") && second == 0) {
                    display.setText("Ошибка");
                    operation = "";
                    newNumber = true;
                    return;
                }
                switch (operation) {
                    case "+": first += second; break;
                    case "-": first -= second; break;
                    case "*": first *= second; break;
                    case "/": first /= second; break;
                }
                display.setText(Double.toString(first));
            } else if (operation.isEmpty() && !display.getText().equals("Ошибка")) {
                first = Double.parseDouble(display.getText());
            }
            operation = key.equals("=") ? "" : key;
            newNumber = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast3_ButtonCalculator().setVisible(true));
    }
}
