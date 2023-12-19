package com.example.killme;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.ArrayList;

public class SnakeBody { // SnakeBody is the component of SnakeBodyList, and creates the snake's body parts.
    public Rectangle snakeBodyPart;

    public SnakeBody() {
        this.snakeBodyPart = new Rectangle(20, 20, Color.GREEN);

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