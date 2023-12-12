package com.example.killme;

import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;

public class Game {



    public static void display(Stage window){

        Canvas canvas = new Canvas(Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        // Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D();
        // Creates the object gc, so we can use it´s methods

        StackPane stack = new StackPane();
        //creates a new layout
        stack.getChildren().add(canvas);
        //adds the canvas

        Scene gameStart = new Scene(stack, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a new scene with the new layout

        Background.draw(gc);
        // Calling the draw method from Background (Wall) class, passes the gc object as an argument
        Food.spawnFood(gc);
        //calls the spawnFood method from the Food class, passes the gc object
        Circle circle = Move.createSnake(); //Creates a reference of type Circle with the name of circle and assigns it to the circle that comes from createSnake
        Move.startMovement(circle); //Start the movement of the Snake (circle)
        stack.getChildren().add(circle); // adds the snake to the stackPane(root or layout IDK they are kind of the same thing)


        gameStart.setOnKeyPressed(e -> { //action event. When something is done something happens
            switch (e.getCode()) {

                case UP: {
                    Move.movementUp(circle); //moves up
                } break;
                case DOWN: {
                    Move.movementDown(circle); // moves down
                } break;
                case RIGHT: {
                    Move.movementRight(circle); //moves right
                } break;
                case LEFT: {
                    Move.movementLeft(circle); //moves left
                } break;
            }
        });





        window.setScene(gameStart);
        //changes the stages scene
        window.show();
        //shows the window




    }

}
