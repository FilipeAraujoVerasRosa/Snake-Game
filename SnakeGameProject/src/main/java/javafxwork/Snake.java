package javafxwork;

import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Snake {
    public static ArrayList<SnakePart> snakeParts;
    public static SnakePart snakeHead;
    public int increment;
    public static int counter;

    public Snake() {

        this.snakeParts = new ArrayList<>();
        snakeHead = new SnakePart();
        this.snakeParts.add(snakeHead);
        snakeHead.setFill(Color.GREENYELLOW);
        snakeHead.setStroke(Color.BLACK);
        this.increment = 20;


        //Only used when spawning snake first time
        for (int i = 0; i < 2; i++) {                                       // a for loop to create 2 new parts for the snake (snake has a head and 2 body parts)
            SnakePart newTail = new SnakePart();
            newTail.setTranslateX(snakeHead.getTranslateX() - increment);   // creates a new SnakeBlock
            this.snakeParts.add(newTail);                                // adds the new block (from line 22) to the list
            // assigns the new block (line 22) as the snakeTail
            newTail.setFill(Color.GREEN);
            newTail.setStroke(Color.BLACK);
            increment += 20;
        }

    }

    public static void snakeGrowing(Snake snake) {
        counter++;
        System.out.println(counter);
        SnakePart newBlock = new SnakePart();
        newBlock.setFill(Color.GREEN);
        newBlock.setStroke(Color.BLACK);
        newBlock.setTranslateX(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateX());
        newBlock.setTranslateY(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateY());
        snake.snakeParts.add(newBlock);
        Game.anchor.getChildren().add(newBlock);
        Game.gc.clearRect(Food.foodX, Food.foodY, Food.foodX, Food.foodY);
        Background.draw();
        Food.spawnFood();

    }

    public static void eatFood(Snake snake) {
        if (Movement.head.getTranslateX() == Food.foodX && Movement.head.getTranslateY() == Food.foodY) {
            snakeGrowing(snake);
        }
    }

}

