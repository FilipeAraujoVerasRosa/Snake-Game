package javafxwork;

import javafx.animation.*;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Movement {

    private final Snake snake;
    public static Timeline tl;
    private static final BooleanProperty upPressed = new SimpleBooleanProperty();
    private static final BooleanProperty leftPressed = new SimpleBooleanProperty();
    private static final BooleanProperty downPressed = new SimpleBooleanProperty();
    private static final BooleanProperty rightPressed = new SimpleBooleanProperty();
    //I don't really know what BooleanProperty is. "Inspired" by random code on YouTube
    //private static BooleanProperty wall = new SimpleBooleanProperty();
    private static final BooleanProperty movementUp = new SimpleBooleanProperty();
    private static final BooleanProperty movementDown = new SimpleBooleanProperty();
    private static final BooleanProperty movementLeft = new SimpleBooleanProperty();
    private static final BooleanProperty movementRight = new SimpleBooleanProperty();

    public static int distance = Background.SQUARE_LENGTH;
    public static int duration = 1;

    Movement () {
        snake = new Snake();
    }
    public void move(Stage window, Scene game, AnchorPane anchor,GraphicsContext gc) {

        for (SnakePart snakeBlock : snake.snakeParts) {
            anchor.getChildren().add(snakeBlock);
        }

        tl = new Timeline(new KeyFrame(Duration.millis(100), new EventHandler<ActionEvent>() {

                public void handle(ActionEvent actionEvent) {

                    if (upPressed.get()) {

                        TranslateTransition moveUp = new TranslateTransition();
                        moveUp.setDuration(Duration.millis(duration));
                        moveUp.setNode(snake.snakeHead);
                        moveUp.setFromX(snake.snakeHead.getTranslateX());
                        moveUp.setToY(snake.snakeHead.getTranslateY() - distance);
                        moveUp.setInterpolator(Interpolator.LINEAR);
                        moveUp.play();
                        movementUp.set(true);
                        movementRight.set(false);
                        movementLeft.set(false);
                        movementDown.set(false);
                        bodyMove(snake.snakeParts);

                    }

                    else if (leftPressed.get()) {
                        TranslateTransition moveLeft = new TranslateTransition();
                        moveLeft.setDuration(Duration.millis(duration));
                        moveLeft.setNode(snake.snakeHead);
                        moveLeft.setFromY(snake.snakeHead.getTranslateY());
                        moveLeft.setToX(snake.snakeHead.getTranslateX() - distance);
                        moveLeft.setInterpolator(Interpolator.LINEAR);
                        moveLeft.play();
                        movementLeft.set(true);
                        movementUp.set(false);
                        movementRight.set(false);
                        movementDown.set(false);
                        bodyMove(snake.snakeParts);
                    }

                    else if (downPressed.get()) {

                        TranslateTransition moveDown = new TranslateTransition();
                        moveDown.setDuration(Duration.millis(duration));
                        moveDown.setNode(snake.snakeHead);
                        moveDown.setFromX(snake.snakeHead.getTranslateX());
                        moveDown.setToY(snake.snakeHead.getTranslateY() + distance);
                        moveDown.setInterpolator(Interpolator.LINEAR);
                        moveDown.play();
                        movementDown.set(true);
                        movementUp.set(false);
                        movementRight.set(false);
                        movementLeft.set(false);
                        bodyMove(snake.snakeParts);
                    }

                    else if (rightPressed.get()) {

                        TranslateTransition moveRight = new TranslateTransition();
                        moveRight.setDuration(Duration.millis(duration));
                        moveRight.setNode(snake.snakeHead);
                        moveRight.setFromY(snake.snakeHead.getTranslateY());
                        moveRight.setToX(snake.snakeHead.getTranslateX() + distance);
                        moveRight.setInterpolator(Interpolator.LINEAR);
                        moveRight.play();
                        movementRight.set(true);
                        movementUp.set(false);
                        movementLeft.set(false);
                        movementDown.set(false);
                        bodyMove(snake.snakeParts);

                    }

                    collision(window,anchor, gc);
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

    public void collision (Stage window, AnchorPane anchor, GraphicsContext gc) {

        if (snake.snakeHead.getTranslateX() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || snake.snakeHead.getTranslateX() <= 0
           || snake.snakeHead.getTranslateY() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || snake.snakeHead.getTranslateY() <= 0) {
            Game.gameOver = true;
            tl.stop();
            downPressed.set(false);
            rightPressed.set(false);
            leftPressed.set(false);
            upPressed.set(false);
            Death.death(window);
        }
        if (snake.snakeHead.getTranslateX() == Food.foodX && snake.snakeHead.getTranslateY() == Food.foodY) {
            snake.eatFood(snake, anchor, gc);
        }
    }
    //Ouroboros
    public void selfCollision(Stage window) {
        for (int i = 4; i < snake.snakeParts.size();i++) {
            if (snake.snakeParts.get(i).getTranslateX() == snake.snakeHead.getTranslateX()
                && snake.snakeParts.get(i).getTranslateY() == snake.snakeHead.getTranslateY()) {
                Game.gameOver = true;
                tl.stop();
                downPressed.set(false);
                rightPressed.set(false);
                leftPressed.set(false);
                upPressed.set(false);
                Death.death(window);
            }
        }
    }

    public void bodyMove(ArrayList<SnakePart> snakeBodyList){
        TranslateTransition body = new TranslateTransition();
        int counter = Background.SQUARE_LENGTH;

        for (int i = snakeBodyList.size() - 1; i > 0; i--) {
            snakeBodyList.get(i).setTranslateY(snakeBodyList.get(i - 1).getTranslateY());
            snakeBodyList.get(i).setTranslateX(snakeBodyList.get(i - 1).getTranslateX());
        }

    }

}