package miniproject.snakegame;

import javafx.scene.shape.Rectangle;

public class SnakeBlock extends Rectangle {
    final static double BLOCK_WIDTH = 20;
    final static double BLOCK_HEIGHT = 20;
    int xPosition; // these really dont have a used atm
    int yPosition;

    public SnakeBlock() {
        super(BLOCK_WIDTH, BLOCK_HEIGHT);
        xPosition = 200;
        yPosition = 200;

        setTranslateX(Background.SCENE_LENGTH / 2f);
        setTranslateY(Background.SCENE_LENGTH / 2f);

    }
}
