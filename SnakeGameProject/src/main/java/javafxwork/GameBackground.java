package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

//This class is responsible for creating the background in the actual game
//It is inspired from a Github project: https://github.com/mahmoudhamwi/Snake
//We did some changes on it, so that it could better fit our desired design
public class GameBackground {

    // Bellow we have the constants used to create our checkered background
    public static final int SCENE_LENGTH = 400; // Defines the size of our scene
    public static final int ROWS = 20; // Defines the amount of rows
    public static final int COLUMNS = 20; // Defines the amount of rows
    public static final int SQUARE_LENGTH = SCENE_LENGTH / ROWS; // Creates the size of the squares in the scene

    //Constructor
    GameBackground() {}

    //Method to draw the Background in the Canvas
    public void drawGameBackground(GraphicsContext gc) {

        // For loops that will go through every row and column.
        // This ensures that we will cover every square in our background

        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {

                // The if statement will define how the squares will be colored.
                // This is what makes the checkered pattern

                if ((row + column) % 2 == 0){

                    // This command will only define the color.
                    // We will actually "paint" it later, with another command
                    gc.setFill(Color.web("69B578"));

                } else {

                    gc.setFill(Color.web("BEB8EB"));
                }

                // The following if statement is used to define the color of our walls
                if (row == 0 || column == 0 || row == ROWS - 1 || column == COLUMNS - 1) {
                    gc.setFill(Color.web("254D32"));
                }

                // This is the command that will "paint" each of the squares.
                // The first two values are the coordinates, while the last ones will define
                // what needs to be painted in terms of the x and y-axis.
                gc.fillRect(row * SQUARE_LENGTH, column * SQUARE_LENGTH, SQUARE_LENGTH, SQUARE_LENGTH);

            }
        }
    }
}
