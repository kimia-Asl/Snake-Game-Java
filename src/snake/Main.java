package snake;

import javax.swing.*;
import java.awt.*;

public class Main {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        GamePanel game = new GamePanel(BOARD_WIDTH, BOARD_HEIGHT);
        BoardPanel board = new BoardPanel(game);

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().setBackground(new Color(15, 20, 30));
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("S N A K E", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(120, 255, 150));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        JLabel scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        frame.add(title, BorderLayout.NORTH);
        frame.add(board, BorderLayout.CENTER);
        frame.add(scoreLabel, BorderLayout.SOUTH);

        Timer timer = new Timer(120, e -> {
            game.update();
            scoreLabel.setText("Score: " + game.getScore());
            board.repaint();
        });

        board.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("SPACE"), "restart");

        board.getActionMap().put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (game.isGameOver() || game.isWon()) {
                    game.reset();
                    scoreLabel.setText("Score: 0");
                    board.repaint();
                }
            }
        });

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        board.requestFocusInWindow();
        timer.start();
    }
}
