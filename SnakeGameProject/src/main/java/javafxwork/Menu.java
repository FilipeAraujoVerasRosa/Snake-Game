package javafxwork;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Menu extends Application {

    // Constant to define our Window Length and avoid magic numbers
    public static final int WINDOW_LENGTH = 400;

    //The start method is an inherited method from the Application class
    //It is where we create the stage and add the first scene to it
    @Override
    public void start(Stage gameWindow) {

        ScoreBoardScreen scoreBoardScreen = new ScoreBoardScreen();

        // Commands four our game Window
        // Defines the size of the window and ensures that it won't be resizable
        gameWindow.setMinWidth(WINDOW_LENGTH);
        gameWindow.setMinHeight(WINDOW_LENGTH);
        gameWindow.setResizable(false);

        // Adds a name to our window
        gameWindow.setTitle("Snake Game");

        //Create the pane that will allow us to add element on top of each other
        StackPane stackPane = new StackPane();

        // Creates an image reference, creates an image object, assigns them together.
        Image icon = new Image("snakeIcon.png");
        //Adds the icon to the Stage(window)
        gameWindow.getIcons().add(icon);

        Button leaderboardButton = new Button("Leaderboard");
        leaderboardButton.setOnAction(e-> scoreBoardScreen.displayScoreBoard(gameWindow));
        leaderboardButton.setTranslateX(0);
        leaderboardButton.setTranslateY(200);



        //Creates the image object that will be used as the Menu background
        Image cobra = new Image ("fakeSnake.png",550,400,true,true);
        //Making the image a node, so we can add it to the layout making it visible to the player.
        ImageView imageView = new ImageView(cobra);

        //Commands for the elements in the Window
        // Creates the start text, as a feedback for the user
        //Text startText = new Text("Press button to start game");

        // Sets the start text's font and size

        //startText.setStyle("-fx-font: 25 TimesNewRoman");
        //startText.setFill(Color.WHITE);

        // Creates a button with text, which will be used to change to the actual game screen
        Button playButton = new Button("Play game");

        // Defines the color of the button
        playButton.setStyle("-fx-background-color: #254D32");

        //Defines the color of the text of the button
        playButton.setTextFill(Color.BLACK);

        //Defining the font size
        Font fontObject = new Font("CourierNew",40);
        playButton.setFont(fontObject);

        // Command to establish the action course
        // After clicking on it, the button will call the display method from the Game class
        // It passes the Stage "window" to ensure that the stage will be the same
        playButton.setOnAction(e-> Game.displayGame(gameWindow));

        // Vbox is a layout that organizes the elements in a vertical order (from up to down)
        VBox vboxLayout = new VBox(20);

        vboxLayout.getChildren().add(leaderboardButton);

        //vboxLayout.setStyle("-fx-background-color: #0D1F22;");

        // This command will organize the elements and center them in the window
        vboxLayout.setAlignment(Pos.CENTER);

        // While this one will add the elements, already organized, in the layout
        //vboxLayout.getChildren().addAll(startText, playButton);
        vboxLayout.getChildren().add(playButton);

        //Adding the elements on top of the background
        stackPane.getChildren().addAll(imageView,vboxLayout);

        //Creating a new scene and adding the layout to it
        Scene menuScene = new Scene(stackPane, Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        //These last commands will add our scene to the stage and then display it
        gameWindow.setScene(menuScene);
        gameWindow.show();

    }

    //This method is required so that we can create a Jar file, and consequently, make an exe. file
    public static void main(String []args) {
        launch(args);
    }
}