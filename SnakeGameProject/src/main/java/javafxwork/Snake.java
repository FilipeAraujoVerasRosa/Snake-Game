package javafxwork;

import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Snake {
    public static ArrayList<SnakePart> snakeParts;
    public static SnakePart snakeHead;
    public int increment;
    public static int counter;

    public Snake() {

        snakeParts = new ArrayList<>();
        snakeHead = new SnakePart();
        snakeParts.add(snakeHead);
        snakeHead.setFill(Color.GREENYELLOW);
        snakeHead.setStroke(Color.BLACK);
        this.increment = 20;


        //Only used when spawning snake first time
        for (int i = 0; i < 140; i++) {                                       // a for loop to create 2 new parts for the snake (snake has a head and 2 body parts)
            SnakePart newTail = new SnakePart();
            newTail.setTranslateX(snakeHead.getTranslateX() - increment);   // creates a new SnakeBlock
            snakeParts.add(newTail);                                // adds the new block (from line 22) to the list
            // assigns the new block (line 22) as the snakeTail
            newTail.setFill(Color.GREEN);
            newTail.setStroke(Color.BLACK);
            increment += 20; // increments so new parts don't spawn on each other
        }

    }

    public static void snakeGrowing(Snake snake) {
        counter++; // uses a global variable to increment everytime the snake gets bigger
        System.out.println(counter); // testing so counter works

        SnakePart snakePart = new SnakePart(); // creating a new snake part
        snakePart.setFill(Color.GREEN);
        snakePart.setStroke(Color.BLACK);

        snakePart.setTranslateX(Snake.snakeParts.get(Snake.snakeParts.size() - 1).getTranslateX()); // sets x pos to where previous snakepart was
        snakePart.setTranslateY(Snake.snakeParts.get(Snake.snakeParts.size() - 1).getTranslateY()); // sets y pos to where previous snakepart was

        Snake.snakeParts.add(snakePart); //add new body part to the list
        Game.anchor.getChildren().add(snakePart); // adds the body part to the anchorPane

        Game.gc.clearRect(Food.foodX, Food.foodY, Food.foodX, Food.foodY); // removes previous food item and some of the background
        Background.draw(); // previous line is why whe repaint the background here

        Food.correctFoodSpawn(); // calls for new food to spawn

    }

    public static void eatFood(Snake snake) { // check collision between snake head and food, if there is a collision the method snakeGrowing is called
        if (Movement.head.getTranslateX() == Food.foodX && Movement.head.getTranslateY() == Food.foodY) {
            snakeGrowing(snake);
        }
    }

}

