package com.example.testajavafx;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;



import java.io.IOException;

public class whateverYouWant extends Application {

    public void start(Stage stage) throws IOException {

        Group root = new Group(Move.createSnake());
        Scene scene = new Scene(root,600,600, Color.GREEN);
        stage.setTitle("Yo!");
        Image icon = new Image("Bird.png");
        stage.getIcons().add(icon);
        Move.startMovement(root);


        scene.setOnKeyPressed(e -> {
                    switch (e.getCode()) {

                        case UP: {
                            Move.movementUp(root);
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






        stage.setScene(scene);
        stage.show();

    }
}
