package javafxwork;

import javafx.scene.shape.Rectangle;

public class SnakePart extends Rectangle {


    public SnakePart() {
        super(Background.SQUARE_LENGTH, Background.SQUARE_LENGTH); // basically creates a square with 20x20

        setTranslateX(Background.SCENE_LENGTH / 2f); // places the snake in the middle of the scene (x-axis)
        setTranslateY(Background.SCENE_LENGTH / 2f); // places the snake in the middle of the scene (y-axis)

    }
}
