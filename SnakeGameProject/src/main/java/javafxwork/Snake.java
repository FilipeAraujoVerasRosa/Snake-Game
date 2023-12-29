package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Snake {
    private ArrayList<SnakePart> snakeParts;
    private SnakePart snakeHead;
    private int increment;
    private static int counter;

    Background background;

    public Snake() {
        background = new Background();
        snakeParts = new ArrayList<>();
        snakeHead = new SnakePart();
        snakeParts.add(snakeHead);
        snakeHead.setFill(Color.GREENYELLOW);
        snakeHead.setStroke(Color.BLACK);
        this.increment = 20;


        //Only used when spawning snake first time
        for (int i = 0; i < 2; i++) {                                       // a for loop to create 2 new parts for the snake (snake has a head and 2 body parts)
            SnakePart newTail = new SnakePart();
            newTail.setTranslateX(snakeHead.getTranslateX() - increment);   // creates a new SnakeBlock
            snakeParts.add(newTail);                                // adds the new block (from line 22) to the list
            // assigns the new block (line 22) as the snakeTail
            newTail.setFill(Color.GREEN);
            newTail.setStroke(Color.BLACK);
            increment += 20; // increments so new parts don't spawn on each other
        }

    }

    public void snakeGrowing(Snake snake, AnchorPane anchor, GraphicsContext gc) {
        counter++; // uses a global variable to increment everytime the snake gets bigger
        System.out.println(counter); // testing so counter works

        SnakePart snakePart = new SnakePart(); // creating a new snake part
        snakePart.setFill(Color.GREEN);
        snakePart.setStroke(Color.BLACK);

        snakePart.setTranslateX(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateX()); // sets x pos to where previous snakepart was
        snakePart.setTranslateY(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateY()); // sets y pos to where previous snakepart was

        snake.snakeParts.add(snakePart); //add new body part to the list
        anchor.getChildren().add(snakePart); // adds the body part to the anchorPane

        gc.clearRect(Food.foodX, Food.foodY, Food.foodX, Food.foodY); // removes previous food item and some of the background
        background.draw(gc); // previous line is why whe repaint the background here

        Food.correctFoodSpawn(snake, gc); // calls for new food to spawn

    }

    public void eatFood(Snake snake, AnchorPane anchor, GraphicsContext gc) { // check collision between snake head and food, if there is a collision the method snakeGrowing is called
        if (snake.snakeHead.getTranslateX() == Food.foodX && snake.snakeHead.getTranslateY() == Food.foodY) {
            snakeGrowing(snake, anchor, gc);
        }
    }

    public SnakePart getSnakeHead() {
        return snakeHead;
    }

    public ArrayList<SnakePart> getSnakeParts() {
        return snakeParts;
    }
}

