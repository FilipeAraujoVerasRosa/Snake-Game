package javafxwork;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

// Class responsible to run the game with all the necessary methods
public class Game {

    //Constructor
    Game() {}

    // Boolean to define if the user lost the game
    public static boolean gameOver = false;

    //Method
    public static void displayGame(Stage gameWindow) {

        // Canvas is a 2D environment that we use to create our Graphic Interface.
        // It is practically an image that we draw upon with the Graphics Context
        Canvas canvas = new Canvas(GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        // The graphics context is a class used to draw on the Canvas, which is what we use to have our Graphic Interface
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Theis command will create a new layout to add to our canvas
        // We decided to use this type of layout because it will help
        // in the snake movement
        AnchorPane anchorPane = new AnchorPane();

        //This command will add our anchor pane to the canvas
        anchorPane.getChildren().add(canvas);

        // Creating a new scene with the anchor layout and with specific measures (Scene length)
        Scene gameScene = new Scene(anchorPane, GameBackground.SCENE_LENGTH, GameBackground.SCENE_LENGTH);

        //This method ensure that the methods have single responsibilities
        runGame(gameWindow, gameScene, anchorPane, gc);

        //Changes the scene from "Menu scene" to "Game scene"
        gameWindow.setScene(gameScene);

    }

    public static void runGame(Stage window, Scene game, AnchorPane anchor, GraphicsContext gc) {
        Snake snake = new Snake();
        Movement movement = new Movement(snake);
        GameBackground background = new GameBackground();

        // Calling the draw method from Background class, so that we can add it to our Graphic Interface
        background.drawGameBackground(gc);

        //Calling the move method that will recognize the snake movement and it's collision
        movement.moveTheSnake(window, game, anchor,gc);

        //Calls the spawn food method from the Food class, so that we can randomly spawn the food
        Food.spawnFood(snake, gc);

    }

}
