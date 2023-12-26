package javafxwork;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Game {

    public static boolean gameOver = false;
    //is true if you lost
    public static void display(Stage window) {

        Canvas canvas = new Canvas(Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D();
        //Creates the object gc, so we can use it´s methods

        AnchorPane anchor = new AnchorPane();
        //creates a new layout

        Snake snake = new Snake();
        //creates a snake object

        anchor.getChildren().add(canvas);
        //adds the canvas to the layout

        Scene game = new Scene(anchor, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a new scene with the new layout

        run(window, game, anchor, snake, gc);
        //calls run method

        window.setScene(game);
        //changes the stages scene

    }


    public static void run (Stage window, Scene game, AnchorPane anchor, Snake snake, GraphicsContext gc) {

        Movement movement = new Movement();
        //creates an object movement

        Background background = new Background();
        //creates an object background

        background.draw(gc);
        // Calling the draw method from Background class which draws the background

        movement.move(window, game, anchor, gc);
        //calls move method that recognizes collision and moves the snake

        Food.correctFoodSpawn(snake, gc);
        //calls the spawnFood method from the Food class which spawns food at random places

    }

}
