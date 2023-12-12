package com.example.testajavafx;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class Move {

    public static Node createSnake (){  // Here we need some other code because the snake is just a shape so far
        Circle circle = new Circle(); //Creating a circle and playing around with different settings
        circle.setCenterX(1.0f);
        circle.setCenterY(135.0f);
        circle.setRadius(20.0f);
        circle.setFill(Color.DARKBLUE);
        circle.setStrokeWidth(20);
        return circle;
    }
    public static void startMovement(Node shape){  //This is the initial movement of the "snake"

        TranslateTransition startMove = new TranslateTransition();
        startMove.setDuration(Duration.millis(1000));        //This is for how long the transition should go on
        startMove.setNode(shape);                               //Here you say which item that should move
        startMove.setToX(shape.getTranslateX()+600);            //This is the point where the shape should go to
        startMove.setInterpolator(Interpolator.LINEAR);         //makes the speed consistent throughout the transition
        startMove.play();                                       //starts the transtion
    }

    public static void movementRight (Node shape){

        TranslateTransition moveRight = new TranslateTransition();
        moveRight.setDuration(Duration.millis(1000));
        moveRight.setNode(shape);
        moveRight.setFromY(shape.getTranslateY());          //getting the coordinates from the Y point where the shape is when the button is pushed
        moveRight.setToX(shape.getTranslateX()+600);        //getting the coordinates from the X point and telling it where the transition ends
        moveRight.setInterpolator(Interpolator.LINEAR);
        moveRight.play();
    }

    public static void movementLeft(Node shape){
        TranslateTransition moveLeft = new TranslateTransition();
        moveLeft.setDuration(Duration.millis(1000));
        moveLeft.setNode(shape);
        moveLeft.setFromY(shape.getTranslateY());
        moveLeft.setToX(shape.getTranslateX()-600);
        moveLeft.setInterpolator(Interpolator.LINEAR);
        moveLeft.play();
    }
    public static void movementUp(Node shape){
        TranslateTransition moveUp = new TranslateTransition();
        moveUp.setDuration(Duration.millis(1000));
        moveUp.setNode(shape);
        moveUp.setFromX(shape.getTranslateX());
        moveUp.setToY(shape.getTranslateY()-600);
        moveUp.setInterpolator(Interpolator.LINEAR);
        moveUp.play();
    }
    public static void movementDown(Node shape){
        TranslateTransition moveDown = new TranslateTransition();
        moveDown.setDuration(Duration.millis(1000));
        moveDown.setNode(shape);
        moveDown.setFromX(shape.getTranslateX());
        moveDown.setToY(shape.getTranslateY()+600);
        moveDown.setInterpolator(Interpolator.LINEAR);
        moveDown.play();
    }
}


//Rectangle rectangle = new Rectangle(0, 100, 100, 75);
//rectangle.setFill(Color.BLUE);
//rectangle.setStrokeWidth(20);
//return rectangle;
//    public static void KeyMove(Node shape){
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

////startMove.setCycleCount(50); //This is for how many cycles the snake should move. (not necessary for this but could be good to know)
//        //startMove.setAutoReverse(false); // make the shape move back again to starting position after reaching its destination. (not necessary)