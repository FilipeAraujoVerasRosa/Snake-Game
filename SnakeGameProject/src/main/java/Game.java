package com.example.killme;

import javafx.animation.*;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Game {

    //over usage of static I know it is a complete mess. Please don't lambast me
    public static Rectangle karl = new Rectangle();
    static Snake snake;
    static AnchorPane stack;
    static int counter;

    private static BooleanProperty upPressed = new SimpleBooleanProperty();
    private static BooleanProperty leftPressed = new SimpleBooleanProperty();
    private static BooleanProperty downPressed = new SimpleBooleanProperty();
    private static BooleanProperty rightPressed = new SimpleBooleanProperty(); //I don't really know what BooleanProperty is. "Inspired" by random code on YouTube
    //    private static BooleanProperty wall = new SimpleBooleanProperty();
    private static BooleanProperty movementUp = new SimpleBooleanProperty();
    private static BooleanProperty movementDown = new SimpleBooleanProperty();
    private static BooleanProperty movementLeft = new SimpleBooleanProperty();
    private static BooleanProperty movementRight = new SimpleBooleanProperty();


    private static Rectangle kantRight = new Rectangle();
    private static Rectangle kantLeft = new Rectangle();
    private static Rectangle kantUp = new Rectangle();
    private static Rectangle kantDown = new Rectangle();

    public static int distance = 20;
    public static int duration = 10;

    static GraphicsContext gc;
    static Canvas canvas;



    public static void display(Stage window){

        canvas = new Canvas(Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        // Creates our canvas
        gc = canvas.getGraphicsContext2D(); // Creates the object gc, so we can use it´s methods

        stack = new AnchorPane(); //I only got the collision to work if I use a group or an AnchorPane otherwise the snake does not spawn in the grid
        //A braver person than me can try to fix that.
        //creates a new layout
        stack.getChildren().add(canvas);
        //adds the canvas

        Scene gameStart = new Scene(stack, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a new scene with the new layout

        Background.draw(gc);
        // Calling the draw method from Background (Wall) class, passes the gc object as an argument
        Food.spawnFood(gc);
        //calls the spawnFood method from the Food class, passes the gc object
        snake = new Snake();
//        if (karl.getTranslateX() == Food.foodkingkillmeX && karl.getTranslateY() == Food.foodkingkillmeY) {
//            System.out.println("Eat you godforsaken snake");
//            snake.grow();
//        }



        for (SnakePart snakeBlock : snake.snakeParts) {
            stack.getChildren().add(snakeBlock);
        }
        karl = snake.snakeHead;
        // karl.setHeight(20);
        // karl.setWidth(20);


        kantLeft.setWidth(20);
        kantLeft.setHeight(400);
        kantLeft.setX(0);
        kantLeft.setY(0);
        stack.getChildren().add(kantLeft);

        kantRight.setWidth(20);
        kantRight.setHeight(400);
        kantRight.setX(380);
        kantRight.setY(0);
        stack.getChildren().add(kantRight);

        kantUp.setWidth(400);
        kantUp.setHeight(20);
        kantUp.setX(0);
        kantUp.setY(0);
        stack.getChildren().add(kantUp);

        kantDown.setWidth(400);
        kantDown.setHeight(20);
        kantDown.setX(0);
        kantDown.setY(380);
        stack.getChildren().add(kantDown);

        //karl.setFill(Color.DEEPPINK);

        //stack.getChildren().add(karl);

        timeline.setCycleCount(Animation.INDEFINITE);
        rightPressed.set(true);
        timeline.play();

        gameStart.setOnKeyPressed(e -> { //action event. When something is done something happens
            downPressed.set(false);
            rightPressed.set(false);
            leftPressed.set(false);
            upPressed.set(false);

            switch (e.getCode()) {

                case UP: {
                    if (movementDown.get()){
                        upPressed.set(false);
                        downPressed.set(true);
                    } else {
                        upPressed.set(true);
                    }
                }
                break;

                case DOWN: {
                    if (movementUp.get()) {
                        downPressed.set(false);
                        upPressed.set(true);
                    } else {
                        downPressed.set(true);
                    }
                } break;

                case RIGHT: {
                    if (movementLeft.get()){
                        rightPressed.set(false);
                        leftPressed.set(true);
                    } else {
                        rightPressed.set(true);
                    }
                } break;

                case LEFT: {
                    if (movementRight.get()){
                        leftPressed.set(false);
                        rightPressed.set(true);
                    } else {
                        leftPressed.set(true);
                    }
                } break;

                default: {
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

        window.setScene(gameStart);
        //changes the stages scene
        window.show();
        //shows the window

    }

    public static void collision () {

        if (karl.getTranslateX() >= kantRight.getX()) {
            System.out.println("collision kantRight");
        }

        if (karl.getTranslateX() <= kantLeft.getX()) {
            System.out.println("Collision kantLeft");
        }

        if (karl.getTranslateY() <= kantUp.getY()) {
            System.out.println("Collision kantUp");
        }

        if (karl.getTranslateY() >= kantDown.getY()) {
            System.out.println("Collision kantDown");
        }

    }


    static Timeline timeline = new Timeline(new KeyFrame(Duration.millis(150), new EventHandler <ActionEvent>() {

        public void handle(ActionEvent actionEvent) {
            if (upPressed.get()) {

                TranslateTransition moveUp = new TranslateTransition();
                moveUp.setDuration(Duration.millis(duration));
                moveUp.setNode(karl);
                moveUp.setFromX(karl.getTranslateX());
                moveUp.setToY(karl.getTranslateY() - distance);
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
                moveLeft.setNode(karl);
                moveLeft.setFromY(karl.getTranslateY());
                moveLeft.setToX(karl.getTranslateX() - distance);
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
                moveDown.setNode(karl);
                moveDown.setFromX(karl.getTranslateX());
                moveDown.setToY(karl.getTranslateY() + distance);
                moveDown.setInterpolator(Interpolator.LINEAR);
                moveDown.play();
                movementDown.set(true);
                movementUp.set(false);
                movementRight.set(false);
                movementLeft.set(false);
                bodyMove(Snake.snakeParts);
            }

            if(rightPressed.get()) {

                TranslateTransition moveRight = new TranslateTransition();
                moveRight.setDuration(Duration.millis(duration));
                moveRight.setNode(karl);
                moveRight.setFromY(karl.getTranslateY());
                moveRight.setToX(karl.getTranslateX() + distance);
                moveRight.setInterpolator(Interpolator.LINEAR);
                moveRight.play();
                movementRight.set(true);
                movementUp.set(false);
                movementLeft.set(false);
                movementDown.set(false);
                bodyMove(Snake.snakeParts);
            }

            //System.out.println(karl.getTranslateX());
            //System.out.println(karl.getTranslateY());
            //System.out.println(Food.foodkingkillmeX);
            //System.out.println(Food.foodkingkillmeY);
            collision();
            eatFood();



        }
        public void snakeGrowing() {
                counter++;
                System.out.println(counter);
                SnakePart newBlock = new SnakePart();
                newBlock.setFill(Color.GREEN);
                newBlock.setStroke(Color.BLACK);
                newBlock.setTranslateX(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateX());
                newBlock.setTranslateY(snake.snakeParts.get(snake.snakeParts.size() - 1).getTranslateY());
                snake.snakeParts.add(newBlock);
                stack.getChildren().add(newBlock);
                gc.clearRect(Food.foodLocationX, Food.foodLocationY, Food.foodLocationX, Food.foodLocationY);
                Background.draw(gc);

                Food.spawnFood(gc);

        }

        public void eatFood () {
            if (karl.getTranslateX() == Food.foodLocationX && karl.getTranslateY() == Food.foodLocationY) {
                System.out.println("Eat you godforsaken snake");
                snakeGrowing();
            }
        }

        public static void bodyMove (ArrayList<SnakePart> snakeBodyList){
            TranslateTransition body = new TranslateTransition();
            int counter = 20;
            //double X = karl.getTranslateX();
            //double Y = karl.getTranslateY();

            for (int i = snakeBodyList.size() - 1; i > 0; i = i - 1) {

                snakeBodyList.get(i).setTranslateY(snakeBodyList.get(i - 1).getTranslateY());
                snakeBodyList.get(i).setTranslateX(snakeBodyList.get(i - 1).getTranslateX());
            }
                //snakeBodyList.get(1).setTranslateY(snakeBodyList.get(0).getTranslateY());
                //snakeBodyList.get(1).setTranslateX(snakeBodyList.get(0).getTranslateX());

//
//            for (int i = 3; i >= 2; i--){
//                snakeBodyList.get(i-1).setTranslateX(snakeBodyList.get(i-2).getTranslateX());
//                snakeBodyList.get(i-1).setTranslateY(snakeBodyList.get(i-2).getTranslateY());
//            }

//            for (int i = 1; i < 2; i++){
//
//                snakeBodyList.get(2).setTranslateY(snakeBodyList.get(1).getTranslateY());
//                snakeBodyList.get(2).setTranslateX(snakeBodyList.get(1).getTranslateX());
//
//                snakeBodyList.get(1).setTranslateY(snakeBodyList.get(0).getTranslateY());
//                snakeBodyList.get(1).setTranslateX(snakeBodyList.get(0).getTranslateX());
//
//
//
//
//            }

            //for (SnakeBlock snakeblock : snakeBodyList){
            //  snakeblock.setTranslateY(Y);
            //  snakeblock.setTranslateX(X);

            // }

        }
    }));

}
