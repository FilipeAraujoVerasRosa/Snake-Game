package com.example.killme;
import javafx.scene.shape.Rectangle;
import java.util.ArrayList;

public class SnakeBody { // SnakeBody is the component of SnakeBodyList, and creates the snake's body parts.
    private Rectangle snakeBodyPart;

    public SnakeBody() {
        this.snakeBodyPart = new Rectangle(20, 20);

    }

    public Rectangle createSnake() {
        return snakeBodyPart;

    }

    public Rectangle getSnakeBody() {
        return this.snakeBodyPart;
    }


    public Rectangle addSnakePart() {
        Rectangle newBodyPart = new Rectangle(20, 20);
        return newBodyPart;
    }




}