package miniproject.snakegame;

import javafx.animation.*;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Movement {

    //over usage of static I know it is a complete mess. Please don't lambast me
    public static Rectangle head = new Rectangle();

    private static BooleanProperty upPressed = new SimpleBooleanProperty();
    private static BooleanProperty leftPressed = new SimpleBooleanProperty();
    private static BooleanProperty downPressed = new SimpleBooleanProperty();
    private static BooleanProperty rightPressed = new SimpleBooleanProperty();
    //I don't really know what BooleanProperty is. "Inspired" by random code on YouTube
    //private static BooleanProperty wall = new SimpleBooleanProperty();
    private static BooleanProperty movementUp = new SimpleBooleanProperty();
    private static BooleanProperty movementDown = new SimpleBooleanProperty();
    private static BooleanProperty movementLeft = new SimpleBooleanProperty();
    private static BooleanProperty movementRight = new SimpleBooleanProperty();

    public static int distance = Background.SQUARE_LENGTH;
    public static int duration = 1;

    public static void move(Stage window, Scene gameStart, AnchorPane anchor){

        Snake snake = new Snake();
        for (SnakeBlock snakeBlock : snake.snakeBodyList) {
            anchor.getChildren().add(snakeBlock);
        }
        head = snake.snakeHead;

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(200), new EventHandler<ActionEvent>() {

            public void handle(ActionEvent actionEvent) {

                if (upPressed.get()) {

                    TranslateTransition moveUp = new TranslateTransition();
                    moveUp.setDuration(Duration.millis(duration));
                    //How long it takes for the snake to move the entered distance
                    moveUp.setNode(head);
                    moveUp.setFromX(head.getTranslateX());
                    moveUp.setToY(head.getTranslateY() - distance); // how far it should move
                    moveUp.setInterpolator(Interpolator.LINEAR);
                    //makes the speed consistent throughout the transition
                    moveUp.play();
                    movementUp.set(true);
                    movementRight.set(false);
                    movementLeft.set(false);
                    movementDown.set(false);
                    bodyMove(Snake.snakeBodyList);

                }

                if (leftPressed.get()) {
                    TranslateTransition moveLeft = new TranslateTransition();
                    moveLeft.setDuration(Duration.millis(duration));
                    moveLeft.setNode(head);
                    moveLeft.setFromY(head.getTranslateY());
                    moveLeft.setToX(head.getTranslateX() - distance);
                    moveLeft.setInterpolator(Interpolator.LINEAR);
                    moveLeft.play();
                    movementLeft.set(true);
                    movementUp.set(false);
                    movementRight.set(false);
                    movementDown.set(false);
                    bodyMove(Snake.snakeBodyList);
                }

                if (downPressed.get()) {

                    TranslateTransition moveDown = new TranslateTransition();
                    moveDown.setDuration(Duration.millis(duration));
                    moveDown.setNode(head);
                    moveDown.setFromX(head.getTranslateX());
                    moveDown.setToY(head.getTranslateY() + distance);
                    moveDown.setInterpolator(Interpolator.LINEAR);
                    moveDown.play();
                    movementDown.set(true);
                    movementUp.set(false);
                    movementRight.set(false);
                    movementLeft.set(false);
                    bodyMove(Snake.snakeBodyList);
                }

                if(rightPressed.get()) {

                    TranslateTransition moveRight = new TranslateTransition();
                    moveRight.setDuration(Duration.millis(duration));
                    moveRight.setNode(head);
                    moveRight.setFromY(head.getTranslateY());
                    moveRight.setToX(head.getTranslateX() + distance);
                    moveRight.setInterpolator(Interpolator.LINEAR);
                    moveRight.play();
                    movementRight.set(true);
                    movementUp.set(false);
                    movementLeft.set(false);
                    movementDown.set(false);
                    bodyMove(Snake.snakeBodyList);

                }

                Game.collision(window, head);


            }

            public void bodyMove(ArrayList<SnakeBlock> snakeBodyList){
                TranslateTransition body = new TranslateTransition();
                int counter = 20;

                for (int i = snakeBodyList.size() - 1; i > 0; i = i - 1) {
                    snakeBodyList.get(i).setTranslateY(snakeBodyList.get(i - 1).getTranslateY());
                    snakeBodyList.get(i).setTranslateX(snakeBodyList.get(i - 1).getTranslateX());
                }

            }

        }));

        tl.setCycleCount(Animation.INDEFINITE);

        tl.play();

        gameStart.setOnKeyPressed(e -> {
            //action event. When something is done something happens
            downPressed.set(false);
            rightPressed.set(false);
            leftPressed.set(false);
            upPressed.set(false);

            switch (e.getCode()) {

                case UP -> {
                    if (movementDown.get()){
                        upPressed.set(false);
                        downPressed.set(true);
                    } else {
                        upPressed.set(true);
                    }
                }
                case DOWN -> {
                    if (movementUp.get()) {
                        downPressed.set(false);
                        upPressed.set(true);
                    } else {
                        downPressed.set(true);
                    }
                }
                case RIGHT -> {
                    if (movementLeft.get()){
                        rightPressed.set(false);
                        leftPressed.set(true);
                    } else {
                        rightPressed.set(true);
                    }
                }
                case LEFT -> {
                    if (movementRight.get()){
                        leftPressed.set(false);
                        rightPressed.set(true);
                    } else {
                        leftPressed.set(true);
                    }
                }
            }
        });

    }

}