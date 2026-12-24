package snake;

import java.util.List;
import java.util.Random;

public class Food {
    private Point location;
    private final Random random = new Random();

    public Food(int width, int height, List<Point> snakeBody) {
        generate(width, height, snakeBody);
    }

    public void generate(int width, int height, List<Point> snakeBody) {
        if (snakeBody.size() >= width * height) {
            location = null;
            return;
        }

        Point candidate;

        do {
            candidate = new Point(
                random.nextInt(width),
                random.nextInt(height)
            );
        } while (snakeBody.contains(candidate));

        location = candidate;
    }

    public Point getLocation() {
        return location;
    }
}
