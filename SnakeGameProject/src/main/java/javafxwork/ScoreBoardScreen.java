package javafxwork;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;

public class ScoreBoardScreen {
    private ScoreBoard scoreBoard;


    public ScoreBoardScreen() {
        scoreBoard = new ScoreBoard();
    }

    public void displayScoreBoard(Stage gameWindow) { //make a button to exit :)
        VBox vboxLayout = new VBox();

        ArrayList<Integer> scoresArrayList = scoreBoard.getScoresArray();


        Text header = new Text(0,200,"The art snake");

        //put in loop you donkey
        Text score1 = new Text(50,200,scoresArrayList.get(0) + "");
        Text score2 = new Text(100,200,scoresArrayList.get(1) + "");
        Text score3 = new Text(150,200, scoresArrayList.get(2) + "");
        Text score4 = new Text(200,200, scoresArrayList.get(3) + "");
        Text score5 = new Text(250,200,scoresArrayList.get(4) + "");


        vboxLayout.getChildren().addAll(header,score1,score2,score3,score4,score5);

        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> Menu.DisplayMenu(gameWindow));
        menuButton.setTranslateX(0);
        menuButton.setTranslateY(200);

        vboxLayout.getChildren().add(menuButton);




        Scene bored = new Scene(vboxLayout,Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        gameWindow.setScene(bored);

    }



}
