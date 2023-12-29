package javafxwork;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Menu extends Application {

    public final int WINDOW_LENGTH = 400;

    @Override
    public void start(Stage window) {

        Text start = new Text("Press button to start game");
        //creates text
        start.setStyle("-fx-font: 25 TimesNewRoman;");
        //sets the text's font and size
        Button play = new Button("Play game");
        //creates a button with text
        play.setStyle("-fx-font: 30 TimesNewRoman;");
        play.setOnAction(e-> Game.display(window));
        //When we click button play it calls the method display from the Game class, and keeps the same stage
        VBox vbox = new VBox(20);
        //This is a layout that puts objects from up to down
        vbox.setAlignment(Pos.CENTER);
        //This center the objects
        vbox.getChildren().addAll(start, play);
        //adds the objects

        Scene menu = new Scene(vbox, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a scene


        window.setMinWidth(WINDOW_LENGTH);
        window.setMinHeight(WINDOW_LENGTH);
        window.setResizable(false);
        //we can't change the window's size
        window.setTitle("Snake Game");
        //window's name
        window.setScene(menu);
        //adds the scene to the stage
        window.show();
        //shows the stage
    }

    public static void main(String []args) {
        launch(args);
    }
}