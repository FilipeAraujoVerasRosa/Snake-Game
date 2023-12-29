package javafxwork;

import javafx.animation.*;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Movement {

    private final Snake snake;
    public static Timeline tl;
    private boolean upPressed;
    private boolean leftPressed;
    private boolean downPressed;
    private boolean rightPressed;

    //"Inspired" by random code on YouTube. But he used boolean property for some reason.
    //private static BooleanProperty wall = new SimpleBooleanProperty();
    private boolean movementUp;
    private boolean movementDown;
    private boolean  movementLeft;
    private boolean movementRight;

    public static int distance = Background.SQUARE_LENGTH;


    Movement (Snake snake) {
        this.snake = snake;

        upPressed = false;
        leftPressed = false;
        downPressed = false;
        rightPressed = false;
        movementUp = false;
        movementDown = false;
        movementLeft = false;
        movementRight = false;
    }
    public void move(Stage window, Scene game, AnchorPane anchor,GraphicsContext gc) {

        for (SnakePart snakeBlock : snake.getSnakeParts()) {
            anchor.getChildren().add(snakeBlock);
        }

        tl = new Timeline(new KeyFrame(Duration.millis(300), new EventHandler<ActionEvent>() {

                public void handle(ActionEvent actionEvent) {
                    int duration = 1;
                    selfCollision(window);

                    if (upPressed) {

                        TranslateTransition moveUp = new TranslateTransition();
                        moveUp.setDuration(Duration.millis(duration));
                        moveUp.setNode(snake.getSnakeHead());
                        moveUp.setFromX(snake.getSnakeHead().getTranslateX());
                        moveUp.setToY(snake.getSnakeHead().getTranslateY() - distance);
                        moveUp.setInterpolator(Interpolator.LINEAR);
                        moveUp.play();
                        movementUp = true;
                        movementRight = false;
                        movementLeft = false;
                        movementDown = false;
                        bodyMove(snake.getSnakeParts());

                    }

                    else if (leftPressed) {
                        TranslateTransition moveLeft = new TranslateTransition();
                        moveLeft.setDuration(Duration.millis(duration));
                        moveLeft.setNode(snake.getSnakeHead());
                        moveLeft.setFromY(snake.getSnakeHead().getTranslateY());
                        moveLeft.setToX(snake.getSnakeHead().getTranslateX() - distance);
                        moveLeft.setInterpolator(Interpolator.LINEAR);
                        moveLeft.play();
                        movementLeft = true;
                        movementUp = false;
                        movementRight = false;
                        movementDown = false;
                        bodyMove(snake.getSnakeParts());
                    }

                    else if (downPressed) {

                        TranslateTransition moveDown = new TranslateTransition();
                        moveDown.setDuration(Duration.millis(duration));
                        moveDown.setNode(snake.getSnakeHead());
                        moveDown.setFromX(snake.getSnakeHead().getTranslateX());
                        moveDown.setToY(snake.getSnakeHead().getTranslateY() + distance);
                        moveDown.setInterpolator(Interpolator.LINEAR);
                        moveDown.play();
                        movementDown = true;
                        movementUp = false;
                        movementRight = false;
                        movementLeft = false;
                        bodyMove(snake.getSnakeParts());
                    }

                    else if (rightPressed) {

                        TranslateTransition moveRight = new TranslateTransition();
                        moveRight.setDuration(Duration.millis(duration));
                        moveRight.setNode(snake.getSnakeHead());
                        moveRight.setFromY(snake.getSnakeHead().getTranslateY());
                        moveRight.setToX(snake.getSnakeHead().getTranslateX() + distance);
                        moveRight.setInterpolator(Interpolator.LINEAR);
                        moveRight.play();
                        movementRight = true;
                        movementUp = false;
                        movementLeft = false;
                        movementDown = false;
                        bodyMove(snake.getSnakeParts());

                    }

                    collision(window,anchor, gc);

                }
            }));

            tl.setCycleCount(Animation.INDEFINITE);
            rightPressed = true;
            tl.play();

            game.setOnKeyPressed(e -> {
                //action event. When something is done something happens
                downPressed = false;
                rightPressed = false;
                leftPressed = false;
                upPressed = false;

                switch (e.getCode()) {

                    case UP -> {
                        if (movementDown) {
                            upPressed = false;
                            downPressed = true;
                        } else {
                            upPressed = true;
                        }
                    }
                    case DOWN -> {
                        if (movementUp) {
                            downPressed = false;
                            upPressed = true;
                        } else {
                            downPressed = true;
                        }
                    }
                    case RIGHT -> {
                        if (movementLeft) {
                            rightPressed = false;
                            leftPressed = true;
                        } else {
                            rightPressed = true;
                        }
                    }
                    case LEFT -> {
                        if (movementRight) {
                            leftPressed = false;
                            rightPressed = true;
                        } else {
                            leftPressed = true;
                        }
                    }
                    default -> {
                        if (movementUp) {
                            upPressed = true;
                        } else if (movementDown) {
                            downPressed = true;
                        } else if (movementRight) {
                            rightPressed = true;
                        } else {
                            leftPressed = true;
                        }
                    }
                }
            });

    }

    public void collision (Stage window, AnchorPane anchor, GraphicsContext gc) {

        if (snake.getSnakeHead().getTranslateX() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || snake.getSnakeHead().getTranslateX() <= 0
           || snake.getSnakeHead().getTranslateY() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || snake.getSnakeHead().getTranslateY() <= 0) {
            Game.gameOver = true;
            tl.stop();
            downPressed = false;
            rightPressed = false;
            leftPressed = false;
            upPressed = false;
            Death.death(window);
        }
        if (snake.getSnakeHead().getTranslateX() == Food.foodX && snake.getSnakeHead().getTranslateY() == Food.foodY) {
            snake.eatFood(snake, anchor, gc);
        }
    }
    //Ouroboros
    public void selfCollision(Stage window) {
        for (int i = 4; i < snake.getSnakeParts().size();i++) {
            if (snake.getSnakeParts().get(i).getTranslateX() == snake.getSnakeHead().getTranslateX()
                && snake.getSnakeParts().get(i).getTranslateY() == snake.getSnakeHead().getTranslateY()) {
                Game.gameOver = true;
                tl.stop();

                //I don't know if these are needed
                downPressed = false;
                rightPressed = false;
                leftPressed = false;
                upPressed = false;
                Death.death(window);
            }
        }
    }

    public void bodyMove(ArrayList<SnakePart> snakeBodyList){
        for (int i = snakeBodyList.size() - 1; i > 0; i--) {
            snakeBodyList.get(i).setTranslateY(snakeBodyList.get(i - 1).getTranslateY());
            snakeBodyList.get(i).setTranslateX(snakeBodyList.get(i - 1).getTranslateX());
        }

    }

}