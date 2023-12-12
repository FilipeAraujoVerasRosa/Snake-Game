package com.example.killme;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class Move {

    public static Circle createSnake () {
        Circle circle = new Circle();
        circle.setCenterX(1.0f);
        circle.setCenterY(135.0f);
        circle.setRadius(10.0f);
        circle.setFill(Color.DARKBLUE);
        circle.setStrokeWidth(20);
        return circle;
    }

    public static void startMovement(Node shape) {
        TranslateTransition startMove = new TranslateTransition();
        startMove.setDuration(Duration.millis(3000)); //How long it takes for the snake to move the entered distance
        startMove.setNode(shape);
        startMove.setToX(shape.getTranslateX() + 600); // how far it should move
        startMove.setInterpolator(Interpolator.LINEAR); //makes the speed consistent throughout the transition
        startMove.play();
    }

    public static void movementRight (Node shape) {
        TranslateTransition moveRight = new TranslateTransition();
        moveRight.setDuration(Duration.millis(3000));
        moveRight.setNode(shape);
        moveRight.setFromY(shape.getTranslateY());
        moveRight.setToX(shape.getTranslateX() + 600);
        moveRight.setInterpolator(Interpolator.LINEAR);
        moveRight.play();
    }

    public static void movementLeft(Node shape) {
        TranslateTransition moveLeft = new TranslateTransition();
        moveLeft.setDuration(Duration.millis(3000));
        moveLeft.setNode(shape);
        moveLeft.setFromY(shape.getTranslateY());
        moveLeft.setToX(shape.getTranslateX() - 600);
        moveLeft.setInterpolator(Interpolator.LINEAR);
        moveLeft.play();
    }

    public static void movementUp(Node shape) {
        TranslateTransition moveUp = new TranslateTransition();
        moveUp.setDuration(Duration.millis(3000));
        moveUp.setNode(shape);
        moveUp.setFromX(shape.getTranslateX());
        moveUp.setToY(shape.getTranslateY() - 600);
        moveUp.setInterpolator(Interpolator.LINEAR);
        moveUp.play();
    }

    public static void movementDown(Node shape) {
        TranslateTransition moveDown = new TranslateTransition();
        moveDown.setDuration(Duration.millis(3000));
        moveDown.setNode(shape);
        moveDown.setFromX(shape.getTranslateX());
        moveDown.setToY(shape.getTranslateY() + 600);
        moveDown.setInterpolator(Interpolator.LINEAR);
        moveDown.play();
    }
}