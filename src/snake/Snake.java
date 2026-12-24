package snake;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private final List<Point> body;
    private char direction;
    private boolean ateFood = false;

    public Snake(int startX, int startY, int length) {
        body = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            body.add(new Point(startX - i, startY));
        }
        this.direction = 'R';
    }

    public List<Point> getBody() {
        return body;
    }

    public Point getHead() {
        return body.get(0);
    }

    public void setDirection(char newDirection) {
        if (isOppositeDirection(this.direction, newDirection)) {
            return;
        }
        if (newDirection == 'U' || newDirection == 'D' || newDirection == 'L' || newDirection == 'R') {
            this.direction = newDirection;
        }
    }

    private boolean isOppositeDirection(char current, char next) {
        return (current == 'U' && next == 'D') ||
               (current == 'D' && next == 'U') ||
               (current == 'L' && next == 'R') ||
               (current == 'R' && next == 'L');
    }

    public void move() {
        Point head = getHead();
        int x = head.getX();
        int y = head.getY();

        switch (direction) {
            case 'U':
                y--;
                break;
            case 'D':
                y++;
                break;
            case 'L':
                x--;
                break;
            case 'R':
                x++;
                break;
            default:
                break;
        }

        body.add(0, new Point(x, y));
        if (!ateFood) {
            body.remove(body.size() - 1);
        } else {
            ateFood = false;
        }
    }

    public void setAteFood(boolean ate) {
        this.ateFood = ate;
    }
}