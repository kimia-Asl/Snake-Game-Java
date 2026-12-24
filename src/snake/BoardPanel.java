package snake;

import javax.swing.*;
import java.awt.*;

public class BoardPanel extends JPanel {
    private final GamePanel game;
    private static final int CELL_SIZE = 25;

    public BoardPanel(GamePanel game) {
        this.game = game;
        setPreferredSize(new Dimension(
            game.getWidth() * CELL_SIZE,
            game.getHeight() * CELL_SIZE
        ));
        setBackground(new Color(20, 25, 35));
        setFocusable(true);
        setupControls();
    }

    private void setupControls() {
        bind("UP", 'U');
        bind("DOWN", 'D');
        bind("LEFT", 'L');
        bind("RIGHT", 'R');

        bind("W", 'U');
        bind("S", 'D');
        bind("A", 'L');
        bind("D", 'R');
    }

    private void bind(String key, char direction) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(key), key
        );

        getActionMap().put(key, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                game.getSnake().setDirection(direction);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = game.getWidth();
        int height = game.getHeight();

        // Grid
        g2.setColor(new Color(35, 42, 55));

        for (int x = 0; x <= width; x++) {
            g2.drawLine(x * CELL_SIZE, 0,
                        x * CELL_SIZE, height * CELL_SIZE);
        }

        for (int y = 0; y <= height; y++) {
            g2.drawLine(0, y * CELL_SIZE,
                        width * CELL_SIZE, y * CELL_SIZE);
        }

        // Food
        Point food = game.getFood().getLocation();

        if (food != null) {
            g2.setColor(new Color(255, 75, 85));
            g2.fillOval(
                food.getX() * CELL_SIZE + 3,
                food.getY() * CELL_SIZE + 3,
                CELL_SIZE - 6,
                CELL_SIZE - 6
            );
        }

        // Snake
        java.util.List<Point> body = game.getSnake().getBody();

        for (int i = body.size() - 1; i >= 0; i--) {
            Point p = body.get(i);

            if (i == 0) {
                g2.setColor(new Color(120, 255, 150));
            } else {
                g2.setColor(new Color(45, 190, 110));
            }

            g2.fillRoundRect(
                p.getX() * CELL_SIZE + 2,
                p.getY() * CELL_SIZE + 2,
                CELL_SIZE - 4,
                CELL_SIZE - 4,
                8,
                8
            );
        }

        // Game over overlay
        if (game.isGameOver() || game.isWon()) {
            g2.setColor(new Color(0, 0, 0, 175));
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 32));

            String message = game.isWon() ? "YOU WIN!" : "GAME OVER";
            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                message,
                (getWidth() - fm.stringWidth(message)) / 2,
                getHeight() / 2
            );

            g2.setFont(new Font("Arial", Font.PLAIN, 16));
            String restart = "Press SPACE to restart";
            fm = g2.getFontMetrics();

            g2.drawString(
                restart,
                (getWidth() - fm.stringWidth(restart)) / 2,
                getHeight() / 2 + 35
            );
        }
    }
}
