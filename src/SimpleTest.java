import javax.swing.*;

public class SimpleTest extends JFrame {

    private JPanel mainPanel;
    private JLabel myLabel;
    private JButton actionButton;

    public SimpleTest() {
        setContentPane(mainPanel);
        setTitle("Simple Test");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);
        actionButton.addActionListener(e ->
                myLabel.setText("Witaj w Swing!")
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleTest().setVisible(true);
        });
    }
}
