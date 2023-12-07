package com.example.testajavafx;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import static javafx.scene.input.KeyEvent.*;

public class Move {

    public static Node createSnake (){
        Circle circle = new Circle();
        circle.setCenterX(1.0f);
        circle.setCenterY(135.0f);
        circle.setRadius(20.0f);
        circle.setFill(Color.BROWN);
        circle.setStrokeWidth(20);
        return circle;
    }

    public static void movementRight (Node shape){

        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.stop();
        translateTransition.setDuration(Duration.millis(3000));
        translateTransition.setNode(shape);
        translateTransition.setByX(650);
        translateTransition.setByY(shape.getLayoutY());
        translateTransition.setCycleCount(50);
        translateTransition.setAutoReverse(false);
        translateTransition.play();


    }
    public static void movementLeft(Node shape){

        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.stop();
        translateTransition.setDuration(Duration.millis(3000));
        translateTransition.setNode(shape);
        translateTransition.setByX(-650);
        translateTransition.setByY(shape.getLayoutY());
        translateTransition.setCycleCount(50);
        translateTransition.setAutoReverse(false);
        translateTransition.play();

    }
    public static void movementUp(Node shape){

        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.stop();
        translateTransition.setDuration(Duration.millis(3000));
        translateTransition.setNode(shape);
        translateTransition.setByY(-650);
        translateTransition.setByX(shape.getLayoutX());
        translateTransition.setCycleCount(50);
        translateTransition.setAutoReverse(false);
        translateTransition.play();

    }
    public static void movementDown(Node shape){

        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.stop();
        translateTransition.setDuration(Duration.millis(3000));
        translateTransition.setNode(shape);
        translateTransition.setByY(650);
        translateTransition.setByX(shape.getLayoutX());
        translateTransition.setCycleCount(50);
        translateTransition.setAutoReverse(false);
        translateTransition.play();

    }


}
