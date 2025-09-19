import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DinoGame extends JPanel implements ActionListener, KeyListener {
    private int dinoY = 250;  // Y position of the dino
    private int dinoVelocity = 0;  // Vertical speed (for jumping)
    private boolean jumping = false;  // Is the dino jumping?

    private int cactusX = 800;  // Initial position of the cactus
    private int cactusWidth = 30;  // Width of the cactus
    private int cactusHeight = 50;  // Height of the cactus

    private int score = 0;  // Score of the game

    private Timer timer;

    public DinoGame() {
        // Set up the panel
        setPreferredSize(new Dimension(800, 400));
        setBackground(Color.CYAN);
        addKeyListener(this);
        setFocusable(true);

        // Create a timer that calls the actionPerformed method every 10ms
        timer = new Timer(10, this);
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        if (jumping) {
            dinoVelocity += 1;  // Gravity
            dinoY += dinoVelocity;

            if (dinoY >= 250) {  // Reset when dino lands
                dinoY = 250;
                dinoVelocity = 0;
                jumping = false;
            }
        }

        // Move the cactus
        cactusX -= 5;  // Move cactus to the left

        // Increment score as long as the cactus is still visible
        if (cactusX < 50 && cactusX + cactusWidth > 0) {
            score++;  // Increase score when cactus passes the dino
        }

        // Reset cactus position if it goes off-screen
        if (cactusX < -cactusWidth) {
            cactusX = 800;
        }

        // Collision check (simplified)
        if (cactusX < 100 && cactusX + cactusWidth > 50 && dinoY >= 250) {
            System.out.println("Game Over!");
            timer.stop();
        }

        repaint();  // Repaint the panel to update the game state
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the Dino (a simple rectangle for this example)
        g.setColor(Color.GREEN);
        g.fillRect(50, dinoY, 40, 40);  // Dino's body

        // Draw the cactus
        g.setColor(Color.RED);
        g.fillRect(cactusX, 250, cactusWidth, cactusHeight);  // Cactus

        // Draw the ground
        g.setColor(Color.GREEN.darker());
        g.fillRect(0, 290, 800, 110);  // Ground

        // Draw the score at the top left corner
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 24));
        g.drawString("Score: " + score, 20, 30);
    }

    // Handle key events
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !jumping) {
            jumping = true;
            dinoVelocity = -15;  // Initial jump speed
        }
    }

    public void keyReleased(KeyEvent e) {}

    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dino Run");
        DinoGame game = new DinoGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}