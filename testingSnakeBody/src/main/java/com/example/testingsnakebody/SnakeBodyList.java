package com.example.testingsnakebody;

import javafx.scene.shape.Rectangle;

import java.util.ArrayList;


public class SnakeBodyList {
    private ArrayList<SnakeBody> snakeBodyList; // SnakeBodyList is the composite and has the component SnakeBody

    public SnakeBodyList() {
        this.snakeBodyList = new ArrayList<SnakeBody>();
    }

    public void addSnakePart(SnakeBody snakePart) {
        this.snakeBodyList.add(snakePart);
    }

}
