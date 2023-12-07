package com.example.testajavafx;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;
import javafx.util.Duration;


import java.io.IOException;

public class whateverYouWant extends Application {

    public void start(Stage stage) throws IOException {

        Group root = new Group(Move.createSnake());
        Scene scene = new Scene(root,600,600, Color.GREEN);
        stage.setTitle("Yo!");
        Image icon = new Image("Bird.png");
        stage.getIcons().add(icon);
        Move.movementRight(root);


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
