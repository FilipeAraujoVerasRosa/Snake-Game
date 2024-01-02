package javafxwork;


import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Death {

    // This class is responsible for creating the Death Scene
    public static void displayDeathScene(Stage gameWindow){

        //Commands for the elements in the Window
        // Creates the game over text, as a feedback for the user
        Text gameOverText = new Text("GAME OVER");

        // Sets the text's font, size and color
        gameOverText.setStyle("-fx-font: 40 TimesNewRoman;");
        gameOverText.setFill(Color.RED);

        // Creates the restart text, adding the font and the size too
        Text restart = new Text("Click the button to play again");
        gameOverText.setStyle("-fx-font: 25 TimesNewRoman;");

        // Creates a button with text, which will be used to change to the new game screen
        Button playAgainButton = new Button("Play again");
        playAgainButton.setStyle("-fx-font: 30 TimesNewRoman;");

        // Command to define what happens when the player clicks on the button
        // Firstly, the boolean "gameOver" will reset to the 'false' value, so that
        // the program can rerun.
        //Then, the button will call the "displayGame" method to display the new game scene
        // while keeping the same stage (that is, the same window)
        playAgainButton.setOnAction(e -> {
            Game.gameOver = false;

            Game.displayGame(gameWindow);

        });

        //Creating a menu button, so that the user has more choices in the game
        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> Menu.DisplayMenu(gameWindow));
        menuButton.setTranslateX(0);
        menuButton.setTranslateY(200);

        // Vbox is a layout that organizes the elements in a vertical order (from up to down)
        VBox vbox = new VBox(20);

        vbox.getChildren().add(menuButton);

        // This command will organize the elements and center them in the window
        vbox.setAlignment(Pos.CENTER);

        // While this one will add the elements, already organized, in the layout
        vbox.getChildren().addAll(restart, gameOverText, playAgainButton);

        //Creating a new scene and adding the layout to it
        Scene replay = new Scene(vbox, Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        //These last commands will add our scene to the stage
        // Here, we won't have the show method, because that is required only once in the application
        gameWindow.setScene(replay);

    }
}
