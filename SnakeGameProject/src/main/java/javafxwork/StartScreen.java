package javafxwork;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//This class is responsible for creating the game stage
// and the starting scene of our game
public class StartScreen extends Application {

    //Global variable. In this case it is global
    // because we use it in other classes such as
    // the Scoreboard class
    public static String username;

    // Constant to define our Window Length and avoid magic numbers
    public static final int WINDOW_LENGTH = 400;

    //The start method is an inherited method from the Application class
    //It is where we create the stage and add the first scene to it
    @Override
    public void start(Stage gameWindow) {

        //Creating a text field to prompt the user
        TextField usernameTextField = new TextField("<Username>");
        usernameTextField.setMaxWidth(150);
        usernameTextField.setAlignment(Pos.CENTER);

        Text textFieldText = new Text("Enter your Username");

        // Commands for our game Window
        // Defines the size of the window and ensures that it won't be resizable
        gameWindow.setMinWidth(WINDOW_LENGTH);
        gameWindow.setMinHeight(WINDOW_LENGTH);
        gameWindow.setResizable(false);

        // Creating the Menu Button
        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> Menu.DisplayMenu(gameWindow));
        Button enterNameButton = new Button("Submit username");


        //Action course after the player adds their username
        enterNameButton.setOnAction (e -> {

            //Preventing the user to add names with commas
            if (usernameTextField.getText().contains(",")) {
                textFieldText.setText("Commas are prohibited in Usernames");

            } else {
                username = usernameTextField.getText();
                textFieldText.setText("Your entered Username is: " + username);

            }
        });

        //Creating the layout for this scene
        VBox vboxLayout = new VBox(20);

        //Adding the username prompt to the layout
        vboxLayout.getChildren().add(textFieldText);
        vboxLayout.getChildren().add(usernameTextField);

        // Creates an image reference, creates an image object, assigns them together.
        Image icon = new Image("snakeIcon.png");
        //Adds the icon to the Stage(window)
        gameWindow.getIcons().add(icon);

        //Defining the font size
        Font fontObject = new Font("CourierNew",40);
        menuButton.setFont(fontObject);

        // This command will add the elements to the layout and center them in the window
        vboxLayout.getChildren().add(enterNameButton);
        vboxLayout.getChildren().add(menuButton);
        vboxLayout.setAlignment(Pos.CENTER);

        //Creating a new scene and adding the layout to it
        Scene startScene = new Scene(vboxLayout,Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        //Adding the scene to the stage and showing it to the player
        gameWindow.setScene(startScene);
        gameWindow.show();
    }

    //This method is required so that we can create a Jar file, and consequently, make an exe. file
    public static void main(String []args) {
        launch(args);
    }

}
