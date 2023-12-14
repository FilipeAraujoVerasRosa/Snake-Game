package com.example.testingsnakebody;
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


    public Rectangle addSnakePart() {
        Rectangle newBodyPart = new Rectangle(20, 20);
        return newBodyPart;
    }

    public static void main(String[] args) {
        SnakeBodyList snakeList = new SnakeBodyList();
        SnakeBody newPart = new SnakeBody();

        snakeList.addSnakePart(newPart);


    }
}