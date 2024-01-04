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
import java.util.ArrayList;

//This class is responsible for display the scoreboard screen
public class LeaderboardScene {
    //Attributes
    private final Leaderboard scoreBoard;

    //Constructor
    public LeaderboardScene() {
        scoreBoard = new Leaderboard();
    }

    public void displayScoreboard(Stage gameWindow) {
        //Window commands ----------------------------------------------------------------------------------------------
        // Adds a name to our window
        gameWindow.setTitle("Snake Game");

        //Commands for our background  ---------------------------------------------------------------------------------

        //Creating the pane that will allow us to add our background for the Start Screen
        StackPane stackPane = new StackPane();

        //Creates the image object that will be used as the background
        Image startBackGround = new Image("background.jpg");
        ImageView imageView = new ImageView(startBackGround);

        //Commands for the other elements in the scene -----------------------------------------------------------------

        //Creating the layout for this scene to add other elements
        VBox vboxLayout = new VBox(20);
        vboxLayout.setAlignment(Pos.CENTER);

        //ArrayList to avoid redundancy and wet code
        ArrayList<LeaderboardEntry> scoresArrayList = scoreBoard.getEntries();

        //Creating a header for the scoreboard
        Text header = new Text(0,200,"Leaderboard: top 5 scores");

        //Defining font and size
        header.setFont(Font.font("Georgia", FontWeight.BOLD, 20));

        //Adding the header to the layout
        vboxLayout.getChildren().addAll(header);

        int y = 50;
        for (int i = 0; i < 5; i++){
            Text score = new Text (y, 200, scoresArrayList.get(i).toString());
            score.setFont(Font.font("Georgia", 20));
            y += 50;

            //Adding the scores to the layout
            vboxLayout.getChildren().addAll(score);

        }

        //Creating a Menu button, so the user can go out of the leaderboard screen
        Button menuButton = new Button("Menu");

        //Setting the size of the button
        menuButton.setMaxWidth(150);
        menuButton.setMinHeight(50);

        //Setting the menu button font, size and color
        menuButton.setTextFill(Color.BLACK);
        menuButton.setFont(Font.font("Georgia", 20));

        //Menu button action
        menuButton.setOnAction(e -> MenuScene.DisplayMenu(gameWindow));

        //Adding the Menu button to the layout
        vboxLayout.getChildren().addAll(menuButton);

        //Adding the elements on top of the background
        stackPane.getChildren().addAll(imageView,vboxLayout);

        //Creating the scene and adding the layout
        Scene scoreboardScene = new Scene(stackPane, GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        //Adding the scene to our stage
        gameWindow.setScene(scoreboardScene);

    }
}
