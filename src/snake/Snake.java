package snake;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Snake {
    private final List<Point> body = new ArrayList<>();
    private char direction = 'R';

    public Snake(int x, int y, int length) {
        for (int i = 0; i < length; i++) {
            body.add(new Point(x - i, y));
        }
    }

    public List<Point> getBody() {
        return Collections.unmodifiableList(body);
    }

    public Point getHead() {
        return body.get(0);
    }

    public Point getNextHead() {
        Point head = getHead();
        int x = head.getX();
        int y = head.getY();

        switch (direction) {
            case 'U': y--; break;
            case 'D': y++; break;
            case 'L': x--; break;
            case 'R': x++; break;
        }

        return new Point(x, y);
    }

    public void setDirection(char newDirection) {
        if ((direction == 'U' && newDirection == 'D') ||
            (direction == 'D' && newDirection == 'U') ||
            (direction == 'L' && newDirection == 'R') ||
            (direction == 'R' && newDirection == 'L')) {
            return;
        }

        direction = newDirection;
    }

    public void move(boolean grow) {
        body.add(0, getNextHead());

        if (!grow) {
            body.remove(body.size() - 1);
        }
    }
}
