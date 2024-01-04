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

//This class is responsible for the Menu Scene in our game
public class MenuScene {

    //Method to display the Menu scene in our stage
    public static void DisplayMenu(Stage gameWindow) {

        //Setting the gameOver boolean so that the user can start the game
        Game.gameOver = false;

        //Window commands ----------------------------------------------------------------------------------------------
        //Creating the Scoreboard
        LeaderboardScene scoreBoardScreen = new LeaderboardScene();

        // Adds a name to our window
        gameWindow.setTitle("Snake Game");

        //Background commands ------------------------------------------------------------------------------------------
        //Create the pane that will allow us to add element on top of each other
        StackPane stackPane = new StackPane();

        //Creates the image object that will be used as the Menu background
        Image menuBackground = new Image ("background.jpg");
        //Making the image a node, so we can add it to the layout making it visible to the player.
        ImageView imageView = new ImageView(menuBackground);

        //Commands for the elements in the Window ----------------------------------------------------------------------

        //Creating the layout for this scene to add the elements
        VBox vboxLayout = new VBox(20);
        vboxLayout.setAlignment(Pos.CENTER);

        // Creates the start text, as a feedback for the user
        Text startText = new Text("Press button to start game");

        //Sets the start text's font and size
        startText.setFont(Font.font("Georgia", FontWeight.BOLD, 20));

        //Adding the scoreboard button
        // which will lead the user to the scoreboard
        Button leaderboardButton = new Button("Leaderboard");

        //Defining the size of the button
        leaderboardButton.setMaxWidth(150);
        leaderboardButton.setMinHeight(50);

        //Setting the font, size and color
        leaderboardButton.setTextFill(Color.BLACK);
        leaderboardButton.setFont(Font.font("Georgia", 20));

        //Action course for scoreboard button
        leaderboardButton.setOnAction(e-> scoreBoardScreen.displayScoreboard(gameWindow));

        // Creates the play button,
        // which will be used to change to the actual game screen
        Button playButton = new Button("Play game");

        //Defines the color of the text of the button
        playButton.setTextFill(Color.BLACK);

        //Defining the size of the button
        playButton.setMaxWidth(150);
        playButton.setMinHeight(50);

        //Defining the font size
        playButton.setFont(Font.font("Georgia", 25));

        // Command to establish the action course
        // After clicking on it, the button will call the display method from the Game class
        // It passes the Stage "window" to ensure that the stage will be the same
        playButton.setOnAction(e-> Game.displayGame(gameWindow));

        //Adding the elements to the Layout
        vboxLayout.getChildren().addAll(startText, playButton, leaderboardButton);

        //Adding the elements on top of the background
        stackPane.getChildren().addAll(imageView,vboxLayout);

        //Creating a new scene and adding the stack pane to it
        Scene menuScene = new Scene(stackPane, GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        //These last commands will add our scene to the stage and then display it
        gameWindow.setScene(menuScene);

    }
}