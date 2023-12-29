package javafxwork;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Game {

    Game() {}

    public static boolean gameOver = false;
    //if true you lost
    public static void display(Stage window) {

        Canvas canvas = new Canvas(Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        // Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D(); // Creates the object gc, so we can use it´s methods

        AnchorPane anchor = new AnchorPane();
        //I only got the collision to work if I use a group or an AnchorPane otherwise the snake does not spawn in the grid
        //creates a new layout

        Snake snake = new Snake();

        anchor.getChildren().add(canvas);
        //adds the canvas

        Scene game = new Scene(anchor, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a new scene with the new layout

        run(window, game, anchor, snake, gc);
        //calls run method

        window.setScene(game);
        //changes the stages scene

    }


    public static void run (Stage window, Scene game, AnchorPane anchor, Snake snake, GraphicsContext gc) {
        Movement movement = new Movement(snake);
        Background background = new Background();

        background.draw(gc);
        // Calling the draw method from Background (Wall) class which draws the background
        movement.move(window, game, anchor,gc);
        //calls move method that recognizes collision and moves the snake
        Food.correctFoodSpawn(snake, gc);
        //calls the spawnFood method from the Food class which spawns food at random places

    }

}
