package miniproject.snakegame;//package com.example.killme;
//
//import javafx.animation.Interpolator;
//import javafx.animation.KeyFrame;
//import javafx.animation.Timeline;
//import javafx.animation.TranslateTransition;
//import javafx.scene.Node;
//import javafx.scene.paint.Color;
//import javafx.scene.shape.Circle;
//import javafx.util.Duration;
//
//public class Move {
//
//    public static int duration = 10;
//    public static int distance = 20;
//
//    public static Circle createSnake () {
//        Circle circle = new Circle();
//
//        circle.setCenterX(200.0);
//        circle.setCenterY(200.0);
//        circle.setRadius(10.0f);
//        circle.setFill(Color.DARKBLUE);
//        circle.setStrokeWidth(20);
//        return circle;
//    }
//
//    public static void startMovement(Node shape) {
//        TranslateTransition startMove = new TranslateTransition();
//        startMove.setDuration(Duration.millis(duration)); //How long it takes for the snake to move the entered distance
//        startMove.setNode(shape);
//        startMove.setToX(shape.getTranslateX() + distance); // how far it should move
//        startMove.setInterpolator(Interpolator.LINEAR); //makes the speed consistent throughout the transition
//        startMove.play();
//    }
//
//    public static void movementRight (Node shape) {
//
//            TranslateTransition moveRight = new TranslateTransition();
//            moveRight.setDuration(Duration.millis(duration));
//            moveRight.setNode(shape);
//            moveRight.setFromY(shape.getTranslateY());
//            moveRight.setToX(shape.getTranslateX() + distance);
//            moveRight.setInterpolator(Interpolator.LINEAR);
//            moveRight.play();
//    }
//
//    public static void movementLeft(Node shape) {
//        TranslateTransition moveLeft = new TranslateTransition();
//        moveLeft.setDuration(Duration.millis(duration));
//        moveLeft.setNode(shape);
//        moveLeft.setFromY(shape.getTranslateY());
//        moveLeft.setToX(shape.getTranslateX() - distance);
//        moveLeft.setInterpolator(Interpolator.LINEAR);
//        moveLeft.play();
//
//    }
//
//    public static void movementUp(Node shape) {
//        TranslateTransition moveUp = new TranslateTransition();
//        moveUp.setDuration(Duration.millis(duration));
//        moveUp.setNode(shape);
//        moveUp.setFromX(shape.getTranslateX());
//        moveUp.setToY(shape.getTranslateY() - distance);
//        moveUp.setInterpolator(Interpolator.LINEAR);
//        moveUp.play();
//
//    }
//
//    public static void movementDown(Node shape) {
//        TranslateTransition moveDown = new TranslateTransition();
//        moveDown.setDuration(Duration.millis(duration));
//        moveDown.setNode(shape);
//        moveDown.setFromX(shape.getTranslateX());
//        moveDown.setToY(shape.getTranslateY() + distance);
//        moveDown.setInterpolator(Interpolator.LINEAR);
//        moveDown.play();
//
//    }
//}