package miniproject.snakegame;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Menu extends Application {

    public final int WINDOW_LENGTH = 400;
    public final int SCENE_LENGTH = 400;

    @Override
    public void start(Stage window){

        Label start = new Label("Press button to start game");
        start.setStyle("-fx-font: 25 TimesNewRoman;");
        Button play = new Button("Play game");
        play.setStyle("-fx-font: 30 TimesNewRoman;");
        play.setOnAction(e-> Game.display(window));
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(start, play);

        Scene menu = new Scene(vbox, SCENE_LENGTH, SCENE_LENGTH);

        window.setMinWidth(WINDOW_LENGTH);
        window.setMinHeight(WINDOW_LENGTH);
        window.setResizable(false);
        window.setTitle("Snake Game");
        window.setScene(menu);
        window.show();
    }
}
