package javafxwork;

import javafx.animation.*;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Movement {

    public static Rectangle head = new Rectangle();
    //makes our snakes head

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

    public static void move(Stage window, Scene game){

            Snake snake = new Snake();
            for (SnakePart snakeBlock : snake.snakeParts) {
                Game.anchor.getChildren().add(snakeBlock);
            }
            head = snake.snakeHead;

            Timeline tl = new Timeline(new KeyFrame(Duration.millis(200), new EventHandler<ActionEvent>() {

                public void handle(ActionEvent actionEvent) {

                    if (upPressed.get()) {

                        TranslateTransition moveUp = new TranslateTransition();
                        moveUp.setDuration(Duration.millis(duration));
                        moveUp.setNode(head);
                        moveUp.setFromX(head.getTranslateX());
                        moveUp.setToY(head.getTranslateY() - distance);
                        moveUp.setInterpolator(Interpolator.LINEAR);
                        moveUp.play();
                        movementUp.set(true);
                        movementRight.set(false);
                        movementLeft.set(false);
                        movementDown.set(false);
                        bodyMove(Snake.snakeParts);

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
                        bodyMove(Snake.snakeParts);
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
                        bodyMove(Snake.snakeParts);
                    }

                    if (rightPressed.get()) {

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
                        bodyMove(Snake.snakeParts);

                    }

                    collision(window, snake);
                    selfCollision(window);

                }


            }));

            tl.setCycleCount(Animation.INDEFINITE);
            rightPressed.set(true);
            tl.play();

            game.setOnKeyPressed(e -> {
                //action event. When something is done something happens
                downPressed.set(false);
                rightPressed.set(false);
                leftPressed.set(false);
                upPressed.set(false);

                switch (e.getCode()) {

                    case UP -> {
                        if (movementDown.get()) {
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
                        if (movementLeft.get()) {
                            rightPressed.set(false);
                            leftPressed.set(true);
                        } else {
                            rightPressed.set(true);
                        }
                    }
                    case LEFT -> {
                        if (movementRight.get()) {
                            leftPressed.set(false);
                            rightPressed.set(true);
                        } else {
                            leftPressed.set(true);
                        }
                    }
                    default -> {
                        if (movementUp.get()) {
                            upPressed.set(true);
                        } else if (movementDown.get()) {
                            downPressed.set(true);
                        } else if (movementRight.get()) {
                            rightPressed.set(true);
                        } else {
                            leftPressed.set(true);
                        }
                    }
                }
            });

    }

    public static void collision (Stage window, Snake snake) {

        if (head.getTranslateX() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || head.getTranslateX() <= 0
           || head.getTranslateY() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || head.getTranslateY() <= 0) {
            Game.gameOver = true;
            Death.death(window);
        }
        if (head.getTranslateX() == Food.foodX && head.getTranslateY() == Food.foodY) {
            Snake.eatFood(snake);
        }
    }
    //Ouroboros
    public static void selfCollision(Stage window) {
        for (int i = 4; i < Snake.snakeParts.size();i++) {
            if (Snake.snakeParts.get(i).getTranslateX() == head.getTranslateX()
                && Snake.snakeParts.get(i).getTranslateY() == head.getTranslateY()) {
                Death.death(window);
            }
        }
    }

    public static void bodyMove(ArrayList<SnakePart> snakeBodyList){
        TranslateTransition body = new TranslateTransition();
        int counter = Background.SQUARE_LENGTH;

        for (int i = snakeBodyList.size() - 1; i > 0; i = i - 1) {
            snakeBodyList.get(i).setTranslateY(snakeBodyList.get(i - 1).getTranslateY());
            snakeBodyList.get(i).setTranslateX(snakeBodyList.get(i - 1).getTranslateX());
        }

    }

}