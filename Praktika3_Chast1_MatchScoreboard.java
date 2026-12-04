import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Praktika3_Chast1_MatchScoreboard extends JFrame {
    private int milan;
    private int madrid;
    private final JLabel result = new JLabel("Result: 0 X 0", SwingConstants.CENTER);
    private final JLabel lastScorer = new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
    private final JLabel winner = new JLabel("Winner: DRAW", SwingConstants.CENTER);

    public Praktika3_Chast1_MatchScoreboard() {
        super("AC Milan vs Real Madrid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 220);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 5, 5));
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        milanButton.addActionListener(e -> score(true));
        madridButton.addActionListener(e -> score(false));
        panel.add(milanButton);
        panel.add(madridButton);
        panel.add(result);
        panel.add(lastScorer);
        panel.add(winner);
        add(panel);
    }

    private void score(boolean forMilan) {
        if (forMilan) {
            milan++;
        } else {
            madrid++;
        }
        result.setText("Result: " + milan + " X " + madrid);
        lastScorer.setText("Last Scorer: " + (forMilan ? "AC Milan" : "Real Madrid"));
        winner.setText("Winner: " + (milan > madrid ? "AC Milan" :
                madrid > milan ? "Real Madrid" : "DRAW"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast1_MatchScoreboard().setVisible(true));
    }
}
