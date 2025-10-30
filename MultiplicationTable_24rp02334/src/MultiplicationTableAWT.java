import java.awt.*;
import java.awt.event.*;

public class MultiplicationTableAWT extends Frame implements ActionListener {
    TextField inputField;
    Button displayButton;
    Label[] tableLabels = new Label[10];

    public MultiplicationTableAWT() {
        // Frame setup
        setTitle("AWT Practice");
        setSize(500, 300);
        setLayout(null);
        setBackground(Color.WHITE);
        setVisible(true);

        // Input field (top-left)
        inputField = new TextField();
        inputField.setBounds(30, 50, 150, 30);
        inputField.setBackground(new Color(255, 153, 51)); // Orange
        inputField.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(inputField);

        // Display button (below input field)
        displayButton = new Button("DISPLAY");
        displayButton.setBounds(70, 100, 80, 30);
        displayButton.setBackground(new Color(51, 102, 153)); // Blue
        displayButton.setForeground(Color.WHITE);
        displayButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(displayButton);
        displayButton.addActionListener(this);

        // Multiplication table labels (right side)
        int startY = 50;
        for (int i = 0; i < 10; i++) {
            tableLabels[i] = new Label("");
            tableLabels[i].setBounds(250, startY + i * 20, 200, 20);
            tableLabels[i].setBackground(new Color(255, 153, 51)); // Orange
            tableLabels[i].setFont(new Font("Monospaced", Font.PLAIN, 14));
            add(tableLabels[i]);
        }

        // Window close handler
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int number = Integer.parseInt(inputField.getText().trim());
            for (int i = 0; i < 10; i++) {
                tableLabels[i].setText(number + " * " + (i + 1) + " = " + (number * (i + 1)));
            }
        } catch (NumberFormatException ex) {
            for (Label label : tableLabels) {
                label.setText("Invalid input");
            }
        }
    }

    public static void main(String[] args) {
        new MultiplicationTableAWT();
    }
}