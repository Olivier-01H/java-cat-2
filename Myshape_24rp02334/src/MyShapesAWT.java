import java.awt.*;
import java.awt.event.*;

public class MyShapesAWT extends Frame {
    public MyShapesAWT() {
        // Frame properties
        setTitle("My shapes");
        setSize(600, 500);
        setLayout(null); // Use absolute positioning
        setBackground(Color.WHITE);

        // Custom close button - mimic the top right red X
        Button closeButton = new Button("X");
        closeButton.setBounds(525, 20, 50, 40); // Adjust as needed
        closeButton.setFont(new Font("Dialog", Font.BOLD, 32));
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        closeButton.addActionListener(e -> System.exit(0));
        add(closeButton);

        // Override paint method for drawing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Show window
        setVisible(true);
    }

    public void paint(Graphics g) {
        // Draw border and header area
        g.setColor(new Color(168, 108, 0)); // brown border
        g.drawRect(10, 10, 575, 435);
        g.drawLine(10, 60, 585, 60); // header line

        // Draw "My shapes" header
        g.setFont(new Font("SansSerif", Font.BOLD, 24));
        g.setColor(Color.BLACK);
        g.drawString("My shapes", 20, 45);

        // Draw smiley face in center
        int centerX = 300, centerY = 250, radius = 120;
        g.setColor(new Color(168, 108, 0)); // brown color

        // Face circle
        g.drawOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);

        // Eyes
        g.fillOval(centerX - 45, centerY - 40, 30, 30);
        g.fillOval(centerX + 15, centerY - 40, 30, 30);

        // Smile (arc)
        g.drawArc(centerX - 55, centerY - 10, 110, 60, 200, 140);
    }

    public static void main(String[] args) {
        new MyShapesAWT();
    }
}
