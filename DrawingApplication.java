import java.awt.*;
import java.awt.event.*;

public class DrawingApplication extends Frame
        implements ActionListener, MouseListener {

    Button redButton, blueButton, greenButton;

    Color shapeColor = Color.RED;

    int x = 100;
    int y = 150;

    DrawingApplication() {

        setTitle("Drawing Application");

        setLayout(new FlowLayout());

        redButton = new Button("Red");
        blueButton = new Button("Blue");
        greenButton = new Button("Green");

        add(redButton);
        add(blueButton);
        add(greenButton);

        redButton.addActionListener(this);
        blueButton.addActionListener(this);
        greenButton.addActionListener(this);

        addMouseListener(this);

        setSize(600, 500);

        setBackground(Color.WHITE);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == redButton) {
            shapeColor = Color.RED;
        }

        else if (e.getSource() == blueButton) {
            shapeColor = Color.BLUE;
        }

        else if (e.getSource() == greenButton) {
            shapeColor = Color.GREEN;
        }

        repaint();
    }

    public void paint(Graphics g) {

        Font f = new Font("Arial", Font.BOLD, 22);
        g.setFont(f);

        g.setColor(Color.BLACK);

        g.drawString("Simple Drawing Application", 150, 80);

        g.setColor(shapeColor);

        g.fillOval(x, y, 120, 120);

        g.fillRect(x + 180, y, 140, 120);
    }

    public void mouseClicked(MouseEvent e) {

        x = e.getX();
        y = e.getY();

        repaint();
    }

    public void mousePressed(MouseEvent e) {}

    public void mouseReleased(MouseEvent e) {}

    public void mouseEntered(MouseEvent e) {}

    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {

        new DrawingApplication();
    }
}