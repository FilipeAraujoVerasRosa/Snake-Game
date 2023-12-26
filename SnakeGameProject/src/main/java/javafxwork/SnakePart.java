package javafxwork;

import javafx.scene.shape.Rectangle;

public class SnakePart extends Rectangle {


    public SnakePart() {
        super(Background.SQUARE_LENGTH, Background.SQUARE_LENGTH);
        //gives the length and height

        setTranslateX(3 * Background.SQUARE_LENGTH);
        setTranslateY(Background.SCENE_LENGTH / 2f );
        //where it spawns

    }
}
