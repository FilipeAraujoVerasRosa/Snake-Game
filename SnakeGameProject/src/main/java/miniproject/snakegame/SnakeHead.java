package miniproject.snakegame;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class SnakeHead extends SnakeBody {

    public Rectangle SnakeHead;

    public SnakeHead() {
        this.SnakeHead = new Rectangle(20,20, Color.BLACK);
    }

}
