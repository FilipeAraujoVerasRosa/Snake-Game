package javafxwork;

import javafx.scene.shape.Rectangle;

public class SnakePart extends Rectangle {

    //This class inherits from the Rectangle class so that we can use its parent's behavior
    public SnakePart() {

        //Creating a square that has the 20x20 size
        super(GameBackground.SQUARE_LENGTH, GameBackground.SQUARE_LENGTH);

        // Places the snake the x-axis we decided would be best (x = 60)
        setTranslateX(3 * GameBackground.SQUARE_LENGTH);

        // Places the snake in the middle of the scene in the y-axis
        setTranslateY(GameBackground.SCENE_LENGTH / 2f );

    }
}
