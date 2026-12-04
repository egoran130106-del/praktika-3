import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Praktika3_Chast3_MenuEditor extends JFrame {
    private final JTextArea text = new JTextArea();

    public Praktika3_Chast3_MenuEditor() {
        super("Текстовый редактор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 280);
        setLocationRelativeTo(null);

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("Файл");
        JMenuItem save = new JMenuItem("Сохранить");
        save.addActionListener(e -> saveText());
        JMenuItem exit = new JMenuItem("Выйти");
        exit.addActionListener(e -> dispose());
        file.add(save);
        file.add(exit);

        JMenu edit = new JMenu("Правка");
        JMenuItem copy = new JMenuItem("Копировать");
        copy.addActionListener(e -> text.copy());
        JMenuItem cut = new JMenuItem("Вырезать");
        cut.addActionListener(e -> text.cut());
        JMenuItem paste = new JMenuItem("Вставить");
        paste.addActionListener(e -> text.paste());
        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        JMenu help = new JMenu("Справка");
        JMenuItem about = new JMenuItem("О программе");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this, "Простой текстовый редактор"));
        help.add(about);
        bar.add(file);
        bar.add(edit);
        bar.add(help);
        setJMenuBar(bar);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        JButton example = new JButton("Кнопка 1");
        example.addActionListener(e -> text.append("Пример текста\n"));
        JButton clear = new JButton("Кнопка 2");
        clear.addActionListener(e -> text.setText(""));
        buttons.add(example);
        buttons.add(clear);
        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(text), BorderLayout.CENTER);
    }

    private void saveText() {
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        if (chooser.showSaveDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
            try (java.io.Writer writer = new java.io.OutputStreamWriter(
                    new java.io.FileOutputStream(chooser.getSelectedFile()), "UTF-8")) {
                writer.write(text.getText());
            } catch (java.io.IOException e) {
                JOptionPane.showMessageDialog(this, "Не удалось сохранить файл");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Praktika3_Chast3_MenuEditor().setVisible(true));
    }
}
