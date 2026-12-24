package snake;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Food {
    private Point location;

    public Food(int width, int height, List<Point> snakeBody) {
        generateNewLocation(width, height, snakeBody);
    }

    public void generateNewLocation(int width, int height, List<Point> snakeBody) {
        List<Point> freeCells = new ArrayList<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Point candidate = new Point(x, y);
                if (!snakeBody.contains(candidate)) {
                    freeCells.add(candidate);
                }
            }
        }

        if (freeCells.isEmpty()) {
            location = null;
            return;
        }

        int index = ThreadLocalRandom.current().nextInt(freeCells.size());
        location = freeCells.get(index);
    }

    public Point getLocation() {
        return location;
    }
}