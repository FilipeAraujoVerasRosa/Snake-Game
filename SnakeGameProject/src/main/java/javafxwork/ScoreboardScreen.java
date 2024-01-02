package javafxwork;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.util.ArrayList;

//This class is responsible for display the scoreboard screen
public class ScoreboardScreen {
    //Attributes
    private final Scoreboard scoreBoard;

    //Constructor
    public ScoreboardScreen() {
        scoreBoard = new Scoreboard();
    }

    public void displayScoreboard(Stage gameWindow) {
        //Creating a layout
        VBox vboxLayout = new VBox();

        //ArrayList to avoid redundancy and wet code
        ArrayList<ScoreboardEntry> scoresArrayList = scoreBoard.getEntries();

        //Creating a header for the scoreboard
        Text header = new Text(0,200,"The art of snake");

        //Creating the score texts
        Text score1 = new Text(50,200,scoresArrayList.get(0).toString());
        Text score2 = new Text(100,200,scoresArrayList.get(1).toString());
        Text score3 = new Text(150,200, scoresArrayList.get(2).toString());
        Text score4 = new Text(200,200, scoresArrayList.get(3).toString());
        Text score5 = new Text(250,200,scoresArrayList.get(4).toString());

        //Adding the elements in our layout
        vboxLayout.getChildren().addAll(header,score1,score2,score3,score4,score5);

        //Creating a Menu button, so the user can go out of the leaderboard screen
        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> Menu.DisplayMenu(gameWindow));

        //Adding the button to the layout
        vboxLayout.getChildren().add(menuButton);
        vboxLayout.setAlignment(Pos.CENTER);

        //Creating the scene and adding the layout
        Scene scoreboardScene = new Scene(vboxLayout,Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        //Adding the scene to our stage
        gameWindow.setScene(scoreboardScene);

    }
}
