package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Background {

    public static final int SCENE_LENGTH = 400;
    public static final int ROWS = 20;
    public static final int COLUMNS = 20;
    public static final int SQUARE_LENGTH = SCENE_LENGTH / ROWS;

    Background() {}
    public void draw(GraphicsContext gc) {
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                //goes through every single square
                if ((row + column) % 2 == 0){
                    gc.setFill(Color.web("69B578"));

                } else {
                    gc.setFill(Color.web("BEB8EB"));
                }
                //chooses the respective colours to make a chess pattern

                if (row == 0 || column == 0 || row == ROWS - 1 || column == COLUMNS - 1) {
                    gc.setFill(Color.web("254D32"));
                }
                //chooses the colours of the walls on the corners

                gc.fillRect(row * SQUARE_LENGTH, column * SQUARE_LENGTH, SQUARE_LENGTH, SQUARE_LENGTH);
                //first two values are the coordinates and how much it will paint in terms of x and y-axis



            }
        }
    }

}
