package javafxwork;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//This class is responsible for creating the game stage
// and the starting scene of our game
public class StartScene extends Application {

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
        // Commands for our game Window --------------------------------------------------------------------------------
        // Defines the size of the window and ensures that it won't be resizable
        gameWindow.setMinWidth(WINDOW_LENGTH);
        gameWindow.setMinHeight(WINDOW_LENGTH);
        gameWindow.setResizable(false);

        // Adds a name to our window
        gameWindow.setTitle("Snake Game");

        //Commands for the window's icon -------------------------------------------------------------------------------
        // Creates an image reference, creates an image object, assigns them together.
        Image icon = new Image("snakeIcon.png");
        //Adds the icon to the Stage(window)
        gameWindow.getIcons().add(icon);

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


        //Feedback text for the user
        Text textFieldText = new Text("Enter your Username");
        textFieldText.setFont(Font.font("Georgia", FontWeight.BOLD, 15));


        //Creating a text field to prompt the user
        TextField usernameTextField = new TextField("<Username>");

        //Setting the username text field font, size and alignment
        usernameTextField.setMaxWidth(150);
        usernameTextField.setFont(Font.font("Georgia", 15));
        usernameTextField.setAlignment(Pos.CENTER);


        //Creating the enter name button
        Button enterNameButton = new Button("Submit username");

        //Font, size and color commands
        enterNameButton.setMaxWidth(150);
        enterNameButton.setTextFill(Color.BLACK);
        enterNameButton.setFont(Font.font("Georgia", 15));


        //Action course for enterName button
        enterNameButton.setOnAction (e -> {
            String enteredUsername = usernameTextField.getText();

            //Preventing the user to add invalid usernames
            if (enteredUsername.contains(",")) {
                textFieldText.setText("Commas are prohibited in Usernames");

            } else if (enteredUsername.isEmpty() || enteredUsername.isBlank()) {
                textFieldText.setText("Username can not be empty");

            } else if (enteredUsername.length() > 15) {
                textFieldText.setStyle("-fx-font-size: 15");
                textFieldText.setText("Username can not have more than 15 characters");


            } else {
                username = usernameTextField.getText();
                textFieldText.setText("Your entered Username is: " + username);

            }
        });


        // Creating the Menu button
        Button menuButton = new Button("Menu");

        //Setting the menu button font, size and color
        menuButton.setTextFill(Color.BLACK);
        menuButton.setMaxWidth(150);
        menuButton.setFont(Font.font("Georgia", 15));

        //Menu action
        menuButton.setOnAction(e -> {

            //Preventing the user from going to the Menu
            // if they didn't add a username
            if (username != null) {

                MenuScene.DisplayMenu(gameWindow);

            } else {
                textFieldText.setText("Your have not entered a username");

            }
        });

        //Adding the username prompt to the layout
        vboxLayout.getChildren().addAll(textFieldText, usernameTextField);

        // Adding the elements to the layout and center them in the window
        vboxLayout.getChildren().addAll(enterNameButton, menuButton);

        //Adding the elements on top of the background
        stackPane.getChildren().addAll(imageView,vboxLayout);

        //Creating a new scene and adding the stack pane to it
        Scene startScene = new Scene(stackPane, GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        //Adding the scene to the stage and showing it to the player
        gameWindow.setScene(startScene);
        gameWindow.show();
    }
}
