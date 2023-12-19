package miniproject.snakegame;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Game {

    public static void display(Stage window){

        Canvas canvas = new Canvas(Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        // Creates our canvas
        GraphicsContext gc = canvas.getGraphicsContext2D(); // Creates the object gc, so we can use it´s methods

        AnchorPane anchor = new AnchorPane(); //I only got the collision to work if I use a group or an AnchorPane otherwise the snake does not spawn in the grid
        //A braver person than me can try to fix that.
        //creates a new layout
        anchor.getChildren().add(canvas);
        //adds the canvas

        Scene gameStart = new Scene(anchor, Background.SCENE_LENGTH, Background.SCENE_LENGTH);
        //creates a new scene with the new layout

        Background.draw(gc);
        // Calling the draw method from Background (Wall) class, passes the gc object as an argument
        Food.spawnFood(gc);
        //calls the spawnFood method from the Food class, passes the gc object

        Movement.move(window, gameStart, anchor);

        window.setScene(gameStart);
        //changes the stages scene
        window.show();
        //shows the window

    }

    public static void collision (Stage window, Node node) {

        if (node.getTranslateX() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH || node.getTranslateX() <= 0 || node.getTranslateY() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH || node.getTranslateY() <= 0) {
            Death.death(window);
        }
        if (node.getTranslateX() == Food.foodkingkillmeX && node.getTranslateY() == Food.foodkingkillmeY) {
            System.out.println("Eat you godforsaken snake");
        }
    }

}
