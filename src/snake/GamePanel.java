package snake;

import java.util.List;
public class GamePanel {
    private final int width;
    private final int height;
    private final Snake snake;
    private final Food food;
    private boolean gameOver = false;

    public GamePanel(int width, int height, Snake snake, Food food) {
        this.width = width;
        this.height = height;
        this.snake = snake;
        this.food = food;
    }

    public void update() {
        if (gameOver) {
            return;
        }

        snake.move();

        if (checkCollision()) {
            gameOver = true;
            return;
        }

        Point foodLocation = food.getLocation();
        if (foodLocation != null && snake.getHead().equals(foodLocation)) {
            snake.setAteFood(true);
            food.generateNewLocation(width, height, snake.getBody());
        }
    }

    private boolean checkCollision() {
        Point head = snake.getHead();

        if (head.getX() < 0 || head.getX() >= width || head.getY() < 0 || head.getY() >= height) {
            return true;
        }

        List<Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }

        return false;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}