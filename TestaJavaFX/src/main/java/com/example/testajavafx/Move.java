package com.example.testajavafx;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import static javafx.scene.input.KeyEvent.*;

public class Move {

    public static Node createSnake (){  // Here we need some other code because the snake is just a shape so far
        Circle circle = new Circle(); //Creating a circle and playing around with different settings
        circle.setCenterX(1.0f);
        circle.setCenterY(135.0f);
        circle.setRadius(20.0f);
        circle.setFill(Color.DARKBLUE);
        circle.setStrokeWidth(20);
        return circle;

        //Rectangle rectangle = new Rectangle(0, 100, 100, 75);  //another shape I tested with
        //rectangle.setFill(Color.BLUE);
        //rectangle.setStrokeWidth(20);
        //return rectangle;

    }
    public static void startMovement(Node shape){  //This is the initial movement of the "snake"

        TranslateTransition startMove = new TranslateTransition();
        startMove.setDuration(Duration.millis(3000));       //This is for how long the transition should go on
        startMove.setNode(shape);           //Here you say which item that should move
        startMove.setToX(650);              //This is the point where the shape should go to
        //moveLeft.setByY(shape.getLayoutY());
        //startMove.setCycleCount(50); //This is for how many cycles the snake should move. (not necessary for this but could be good to know)
        //startMove.setAutoReverse(false); // make the shape move back again to starting position after reaching its destination. (not necessary)
        startMove.play(); //starts the transtion

    }

    public static void movementRight (Node shape){

        TranslateTransition moveRight = new TranslateTransition();

        moveRight.setDuration(Duration.millis(3000));
        moveRight.setNode(shape);
        moveRight.setFromX(shape.getTranslateX()); //getting the coordinates from the pont where the shape is when the button is pushed
        moveRight.setFromY(shape.getTranslateY()); //   -"-
        moveRight.setToX(650);
        //moveRight.setByY(shape.getLayoutY());
        //moveRight.setByY(shape.getLayoutY());
        //moveRight.setCycleCount(50);
        //moveRight.setAutoReverse(false);
        moveRight.play();


    }
    public static void movementLeft(Node shape){

        TranslateTransition moveLeft = new TranslateTransition();
        moveLeft.setDuration(Duration.millis(3000));
        moveLeft.setNode(shape);
        moveLeft.setFromX(shape.getTranslateX());
        moveLeft.setFromY(shape.getTranslateY());
        moveLeft.setToX(-650);
        //moveLeft.setByY(shape.getLayoutY());
        //moveLeft.setCycleCount(50);
        //moveLeft.setAutoReverse(false);
        moveLeft.play();

    }
    public static void movementUp(Node shape){

        TranslateTransition moveUp = new TranslateTransition();
        moveUp.setDuration(Duration.millis(3000));
        moveUp.setNode(shape);
        moveUp.setFromX(shape.getTranslateX());
        moveUp.setFromY(shape.getTranslateY());
        moveUp.setToY(-650);


        //moveUp.setByX(shape.getLayoutX());
        //moveUp.setCycleCount(50);
        //moveUp.setAutoReverse(false);
        moveUp.play();

    }
    public static void movementDown(Node shape){

        TranslateTransition moveDown = new TranslateTransition();
        moveDown.setDuration(Duration.millis(3000));
        moveDown.setNode(shape);
        moveDown.setFromX(shape.getTranslateX());
        moveDown.setFromY(shape.getTranslateY());
        moveDown.setToY(650);
        //moveDown.setByX(shape.getLayoutX());
        //moveDown.setCycleCount(50);
        //moveDown.setAutoReverse(false);
        moveDown.play();

    }
//    public static void KeyMove(Node shape){           //just testing something you can clean it away
//        if (KeyEvent.KEY_PRESSED.equals(KeyCode.UP)){
//            Move.movementUp(shape);
//        } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.DOWN)) {
//            Move.movementDown(shape);
//        } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.RIGHT)) {
//            Move.movementRight(shape);
//        } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.LEFT)) {
//            Move.movementLeft(shape);
//        }
//
//    }


}
