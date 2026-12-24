package snake;

import java.util.List;

public class GamePanel {
    private final int width;
    private final int height;
    private Snake snake;
    private Food food;
    private boolean gameOver;
    private boolean won;
    private int score;

    public GamePanel(int width, int height) {
        this.width = width;
        this.height = height;
        reset();
    }

    public void reset() {
        snake = new Snake(width / 2, height / 2, 3);
        food = new Food(width, height, snake.getBody());
        gameOver = false;
        won = false;
        score = 0;
    }

    public void update() {
        if (gameOver || won) return;

        Point nextHead = snake.getNextHead();
        boolean eating = nextHead.equals(food.getLocation());

        snake.move(eating);

        Point head = snake.getHead();

        if (head.getX() < 0 || head.getX() >= width ||
            head.getY() < 0 || head.getY() >= height) {
            gameOver = true;
            return;
        }

        List<Point> body = snake.getBody();

        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                gameOver = true;
                return;
            }
        }

        if (eating) {
            score += 10;
            food.generate(width, height, snake.getBody());

            if (food.getLocation() == null) {
                won = true;
            }
        }
    }

    public Snake getSnake() { return snake; }
    public Food getFood() { return food; }
    public int getScore() { return score; }
    public boolean isGameOver() { return gameOver; }
    public boolean isWon() { return won; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
