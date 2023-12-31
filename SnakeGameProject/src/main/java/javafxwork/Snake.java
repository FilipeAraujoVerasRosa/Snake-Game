package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Snake {

    // Attributes
    private ArrayList<SnakePart> snakeParts;

    // The snake head will be used for steering the snake movement
    private SnakePart snakeHead;

    //The increment will ensure that the snake doesn't spawn on itself
    private int increment;
    private Background background;

    //This attributes will count the amount of food that the snake eats
    private int counter;

    //Constructor
    public Snake() {
        this.background = new Background();
        this.snakeParts = new ArrayList<>();
        this.snakeHead = new SnakePart();
        this.snakeParts.add(snakeHead);

        //Will define the colors of the snake head
        this.snakeHead.setFill(Color.GREENYELLOW);
        this.snakeHead.setStroke(Color.BLACK);

        //Will create the snake body
        this.increment = 20;
        createSnakeBody();

        this.counter = 0;

    }

    //Getters
    public SnakePart getSnakeHead() {
        return snakeHead;
    }

    public ArrayList<SnakePart> getSnakeParts() {
        return snakeParts;
    }

    public int getCounter() {
        return this.counter;
    }

    //Class behavior

    public void createSnakeBody() {
        // For loop to creates the first 2 body parts of the snake
        //It will be used when spawning the snake for the first time
        // And it will ensure that the snake always spawns with 3 squares

        for (int i = 0; i < 2; i++) {

            //Creates a new body part named "newTail"
            SnakePart newTail = new SnakePart();

            // Spawning the new body part after the previous one
            newTail.setTranslateX(snakeHead.getTranslateX() - increment);
            snakeParts.add(newTail);

            //Defines the color of the body
            newTail.setFill(Color.GREEN);
            newTail.setStroke(Color.BLACK);

            // Increments so new parts don't spawn on each other
            increment += 20;
        }

    }

    public void snakeGrowing(AnchorPane anchor, GraphicsContext gc) {
        //Commands for the counter
        counter++;
        System.out.println(counter); // testing so counter works

        //Variables used for the location of the new body part
        int snakeSize = snakeParts.size() - 1;
        double newPositionX = this.snakeParts.get(snakeSize).getTranslateX();
        double newPositionY = this.snakeParts.get(snakeSize).getTranslateY();

        //Creating the new snake body part
        SnakePart newSnakePart = new SnakePart();
        newSnakePart.setFill(Color.GREEN);
        newSnakePart.setStroke(Color.BLACK);

        // Sets the new snake part to the x and y-coordinates from the previous snake part
        newSnakePart.setTranslateX(newPositionX);
        newSnakePart.setTranslateY(newPositionY);

        //Adding the new body part to the ArrayList
        this.snakeParts.add(newSnakePart);

        //Adding the body part to the anchor pane, so that we have a graphical representation
        anchor.getChildren().add(newSnakePart);

        //Removes the previous food item
        gc.clearRect(Food.foodX, Food.foodY, Background.SQUARE_LENGTH, Background.SQUARE_LENGTH);

        //Considering that the previous command also clears the background,
        // we need to use this command to repaint it
        background.drawBackground(gc);

        //Spawning the new food
        Food.correctFoodSpawn(this, gc);

    }

    public void eatFood(AnchorPane anchor, GraphicsContext gc) {
        // This method checks the collision between snake head and food,
        // if there is a collision, then it will call the snakeGrowing method

        //is this needed?????????
        if (this.snakeHead.getTranslateX() == Food.foodX && this.snakeHead.getTranslateY() == Food.foodY) {
            snakeGrowing(anchor, gc);

        }
    }
}

