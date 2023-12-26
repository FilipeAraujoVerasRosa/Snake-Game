package javafxwork;


import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Death {

    public static void death (Stage window){
        //it is not working properly yet

        System.out.println("lobster cake");

        Text start = new Text("GAME OVER");
        //creates text
        start.setStyle("-fx-font: 40 TimesNewRoman;");
        //sets the text's font and size
        start.setFill(Color.RED);
        Text restart = new Text("Click the button to play again");
        //creates text
        start.setStyle("-fx-font: 25 TimesNewRoman;");
        Button play = new Button("Play again");
        //creates a button with text
        play.setStyle("-fx-font: 30 TimesNewRoman;");
        play.setOnAction(e -> {
            System.out.println("banana");
            Game.gameOver = false;

            Game.display(window);
        });
        //When we click button play it calls the method display from the Game class, and keeps the same stage
        VBox vbox = new VBox(20);
        //This is a layout that puts objects from up to down
        vbox.setAlignment(Pos.CENTER);
        //This center the objects
        vbox.getChildren().addAll(restart, start, play);
        //adds the objects

        Scene replay = new Scene(vbox, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a scene

        //we can't change the window's size
        window.setScene(replay);
        //adds the scene to the stage

    }

}
