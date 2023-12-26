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

        Text start = new Text("GAME OVER");
        //creates text saying game over
        start.setStyle("-fx-font: 40 TimesNewRoman;");
        //sets the text's font and size
        start.setFill(Color.RED);
        //paints the text red
        Text restart = new Text("Click the button to play again");
        start.setStyle("-fx-font: 25 TimesNewRoman;");
        Button play = new Button("Play again");
        //creates a button with text saying play again
        play.setStyle("-fx-font: 30 TimesNewRoman;");
        play.setOnAction(e -> {
            Game.gameOver = false;
            Game.display(window);
        });
        //When we click button play it calls the method display from the Game class, and keeps the same stage
        VBox vbox = new VBox(20);
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(restart, start, play);

        Scene replay = new Scene(vbox, Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        window.setScene(replay);

    }

}
