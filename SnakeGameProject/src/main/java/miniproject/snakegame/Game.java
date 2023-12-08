package miniproject.snakegame;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Game {

    public static final int SCENE_LENGTH = 400;

    public static void display(Stage window){

        Canvas canvas = new Canvas(SCENE_LENGTH, SCENE_LENGTH); // Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D(); // Creates the object gc, so we can use it´s methods



        AnchorPane anchor = new AnchorPane();
        anchor.getChildren().add(canvas);

        Scene gameStart = new Scene(anchor, SCENE_LENGTH, SCENE_LENGTH);

        Background.draw(gc); // Calling the draw method from Wall class, passes the gc object as an argument
        Food.spawnFood(gc);

        window.setScene(gameStart);
        window.show();

    }

}
