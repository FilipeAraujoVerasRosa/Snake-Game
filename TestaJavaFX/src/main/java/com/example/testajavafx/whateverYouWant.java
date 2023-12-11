package com.example.testajavafx;

import javafx.animation.KeyValue;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;



import java.io.IOException;

public class whateverYouWant extends Application {

    public void start(Stage stage) throws IOException {

        Group root = new Group(Move.createSnake()); //calling the method "createSnake" from the class "Move"
        Scene scene = new Scene(root,600,600, Color.GREEN); //Creatng the scene
        stage.setTitle("Yo!"); //Setting a title (not necessary)
        Image icon = new Image("Bird.png"); //Creating an icon image (not necessarey)
        stage.getIcons().add(icon); //belongs to the image (not necessary)
        Move.startMovement(root); //Calling the method "StartMovement" from class "Move".
            // This is making the shape move from the start.


        scene.setOnKeyPressed(e -> {        //Switch case to make the shape follow the key input
                    switch (e.getCode()) {

                        case UP: {                  //UP,DOWN,RIGHT,LEFT are built in Enums
                            Move.movementUp(root); //Calling the methods in class "move" that belongs to the command
                        }break;
                        case DOWN: {
                            Move.movementDown(root);
                        }break;
                        case RIGHT: {
                            Move.movementRight(root);
                        }break;
                        case LEFT: {
                            Move.movementLeft(root);
                        }break;
                    }
        });

        //  if (KeyEvent.KEY_PRESSED.equals(KeyCode.UP)){
        //        Move.movementUp(root);
        //    } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.DOWN)) {
        //        Move.movementDown(root);
        //    } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.RIGHT)) {
        //        Move.movementRight(root);
        //    } else if (KeyEvent.KEY_PRESSED.equals(KeyCode.LEFT)) {
        //        Move.movementLeft(root);
        //    }

        //}




        stage.setScene(scene); // Adding the scene to the stage
        stage.show();  // showing the stage

    }
}
