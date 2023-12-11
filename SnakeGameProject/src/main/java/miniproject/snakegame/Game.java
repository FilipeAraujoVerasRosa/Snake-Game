package miniproject.snakegame;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Game {

    public static final int SCENE_LENGTH = 400;

    public static void display(Stage window){

        Canvas canvas = new Canvas(SCENE_LENGTH, SCENE_LENGTH);
        // Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D();
        // Creates the object gc, so we can use it´s methods

        StackPane stack = new StackPane();
        //creates a new layout
        stack.getChildren().add(canvas);
        //adds the canvas

        Scene gameStart = new Scene(stack, SCENE_LENGTH, SCENE_LENGTH);
        //creates a new scene with the new layout

        Background.draw(gc);
        // Calling the draw method from Wall class, passes the gc object as an argument
        Food.spawnFood(gc);
        //calls the spawnFood method from the Food class, passes the gc object

        window.setScene(gameStart);
        //changes the stages scene
        window.show();
        //shows the window

    }

}
