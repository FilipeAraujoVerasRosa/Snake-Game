package com.example.killme;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;

public class Snake {
    static ArrayList<SnakeBlock> snakeBodyList;
    static SnakeBlock snakeHead;
    SnakeBlock snakeTail;
    int increment;

    public Snake() {

        this.snakeBodyList = new ArrayList<>();
        snakeHead = new SnakeBlock();
        this.snakeBodyList.add(snakeHead);
        snakeHead.setFill(Color.GREENYELLOW);
        snakeHead.setStroke(Color.BLACK);
        this.increment = 20;


        //Only used when spawning snake first time
        for (int i = 0; i < 2; i++) {                                       // a for loop to create 2 new parts for the snake (snake has a head and 2 body parts)
            SnakeBlock newTail = new SnakeBlock();
            newTail.setTranslateX(snakeHead.getTranslateX() - increment);   // creates a new SnakeBlock
            this.snakeBodyList.add(newTail);                                // adds the new block (from line 22) to the list
            // assigns the new block (line 22) as the snakeTail
            newTail.setFill(Color.FORESTGREEN);
            newTail.setStroke(Color.BLACK);
            increment += 20;
        }

    }
    public void grow() {
        SnakeBlock newTail = new SnakeBlock();
        newTail.setTranslateX(snakeHead.getTranslateX() - increment);
        this.snakeBodyList.add(newTail);

        newTail.setFill(Color.FORESTGREEN);
        newTail.setStroke(Color.BLACK);
        increment += 20;
    }
    /*public SnakeBlock getParts() {              // we haven't figured out a good way to return each part of the snake
        return this.snakeBodyList.get(0);       // to the group root once the snake is created
        }

    public SnakeBlock getPartsTwo() {
        return this.snakeBodyList.get(1);
    }

    public SnakeBlock getPartsThree() {
        return this.snakeBodyList.get(2);
    }*/
}

