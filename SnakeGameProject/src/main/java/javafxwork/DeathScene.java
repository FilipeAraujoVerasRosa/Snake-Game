package javafxwork;


import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

// This class is responsible for creating the Death Scene
public class DeathScene {
    public static void displayDeathScene(Stage gameWindow){

        //Background commands ------------------------------------------------------------------------------------------
        //Create the pane that will allow us to add element on top of each other
        StackPane stackPane = new StackPane();

        //Creates the image object that will be used as the Menu background
        Image deathBackground = new Image ("background.jpg");
        //Making the image a node, so we can add it to the layout making it visible to the player.
        ImageView imageView = new ImageView(deathBackground);

        //Commands for the elements in the Window ----------------------------------------------------------------------

        // Vbox is a layout that organizes the elements in a vertical order (from up to down)
        VBox vboxLayout = new VBox(20);
        vboxLayout.setAlignment(Pos.CENTER);

        // Creates the game over text, as a feedback for the user
        Text gameOverText = new Text("GAME OVER");

        // Sets the text's font, size and color
        gameOverText.setFont(Font.font("Georgia", FontWeight.BOLD, 20));
        gameOverText.setFill(Color.RED);

        // Creates a button with text, which will be used to change to the new game screen
        Button playAgainButton = new Button("Play again");

        //Defining the size of the button
        playAgainButton.setMaxWidth(150);
        playAgainButton.setMinHeight(50);

        //Font, size and color commands
        playAgainButton.setTextFill(Color.BLACK);
        playAgainButton.setFont(Font.font("Georgia", 20));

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

        //Defining the size of the button
        menuButton.setMaxWidth(150);
        menuButton.setMinHeight(50);

        //Font, size and color commands
        menuButton.setTextFill(Color.BLACK);
        menuButton.setFont(Font.font("Georgia", 20));

        //Action course for menu button
        menuButton.setOnAction(e -> MenuScene.DisplayMenu(gameWindow));

        // Adding the elements, already organized, in the layout
        vboxLayout.getChildren().addAll(gameOverText, playAgainButton, menuButton);

        //Adding the elements on top of the background
        stackPane.getChildren().addAll(imageView,vboxLayout);

        //Creating a new scene and adding the stack pane to it
        Scene replay = new Scene(stackPane, GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        //These last commands will add our scene to the stage
        // Here, we won't have the show method, because that is required only once in the application
        gameWindow.setScene(replay);

    }
}
