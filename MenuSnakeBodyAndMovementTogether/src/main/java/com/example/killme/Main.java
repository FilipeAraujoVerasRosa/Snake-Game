package com.example.killme;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Group root = new Group();
        Scene scene = new Scene(root, 400, 400, Color.LIGHTBLUE);
        stage.setScene(scene);



        Snake snake = new Snake();

        for (SnakeBlock snakeBlock : snake.snakeBodyList) {
            root.getChildren().add(snakeBlock);
        }

        //root.getChildren().addAll(snake.getParts(), snake.getPartsTwo(), snake.getPartsThree());

        stage.setResizable(false);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
