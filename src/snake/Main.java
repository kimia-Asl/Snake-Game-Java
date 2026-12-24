package snake;

import java.util.Scanner;

public class Main {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;

    public static void main(String[] args) {
        Snake snake = new Snake(5, 5, 3);
        Food food = new Food(BOARD_WIDTH, BOARD_HEIGHT, snake.getBody());
        GamePanel game = new GamePanel(BOARD_WIDTH, BOARD_HEIGHT, snake, food);

        try (Scanner scanner = new Scanner(System.in)) {
            while (!game.isGameOver()) {
                System.out.println("Current head: " + snake.getHead());
                System.out.println("Food at: " + food.getLocation());

                System.out.print("Enter direction (U/D/L/R): ");
                String input = scanner.nextLine().trim().toUpperCase();

                if (!input.isEmpty()) {
                    snake.setDirection(input.charAt(0));
                }

                game.update();
            }
        }

        System.out.println("Game Over!");
    }
}