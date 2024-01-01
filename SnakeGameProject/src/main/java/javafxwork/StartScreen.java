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

public class StartScreen extends Application {



    private TextField textField;
    public static String username;

    // Constant to define our Window Length and avoid magic numbers
    public static final int WINDOW_LENGTH = 400;

    //The start method is an inherited method from the Application class
    //It is where we create the stage and add the first scene to it

    @Override
    public void start(Stage gameWindow) {
        textField = new TextField("<Username>");
        textField.setMaxWidth(150);
        textField.setAlignment(Pos.CENTER);

        Text textFieldText = new Text("Enter your Username");

        // Commands for our game Window
        // Defines the size of the window and ensures that it won't be resizable
        gameWindow.setMinWidth(WINDOW_LENGTH);
        gameWindow.setMinHeight(WINDOW_LENGTH);
        gameWindow.setResizable(false);

        VBox vboxLayout = new VBox(20);
        Button menuButton = new Button("Menu");
        menuButton.setOnAction(e -> Menu.DisplayMenu(gameWindow));

        Button enterNameButton = new Button("Submit username");

        enterNameButton.setOnAction (e -> {
            if (!textField.getText().contains(",")) {
                username = textField.getText();
                textFieldText.setText("Your entered Username is: " + username);
                System.out.println(username);
            } else {
                textFieldText.setText("Commas are prohibited in Usernames");
            }
        });


        vboxLayout.getChildren().add(textFieldText);
        vboxLayout.getChildren().add(textField);

        // Creates an image reference, creates an image object, assigns them together.
        Image icon = new Image("snakeIcon.png");
        //Adds the icon to the Stage(window)
        gameWindow.getIcons().add(icon);

        //Defining the font size
        Font fontObject = new Font("CourierNew",40);
        menuButton.setFont(fontObject);
        // This command will organize the elements and center them in the window



        vboxLayout.getChildren().add(enterNameButton);
        vboxLayout.getChildren().add(menuButton);
        vboxLayout.setAlignment(Pos.CENTER);


        //Creating a new scene and adding the layout to it
        Scene startScene = new Scene(vboxLayout,Background.SCENE_LENGTH, Background.SCENE_LENGTH);

        gameWindow.setScene(startScene);
        gameWindow.show();
    }

    //This method is required so that we can create a Jar file, and consequently, make an exe. file
    public static void main(String []args) {
        launch(args);
    }

}
