package miniproject.snakegame;

import javafx.scene.shape.Rectangle;

import java.util.ArrayList;


public class SnakeBodyList {
    public ArrayList<SnakeBody> snakeBodyList; // SnakeBodyList is the composite and has the component SnakeBody

    public SnakeBodyList() {
        this.snakeBodyList = new ArrayList<SnakeBody>();
    }

    public void addSnakePart(SnakeBody snakePart) {
        this.snakeBodyList.add(snakePart);
    }

    public ArrayList<SnakeBody> getSnakeBodyList() {
        return this.snakeBodyList;
    }

    public Rectangle getSnakeHead() {
        return snakeBodyList.get(0).getSnakeBody();
    }

}
