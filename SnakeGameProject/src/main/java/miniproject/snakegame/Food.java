package miniproject.snakegame;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Food {

    public static final int SCENE_LENGTH = 400;
    public static final int ROWS = 20;
    public static final int COLUMNS = 20;
    public static final int SQUARE_LENGTH = SCENE_LENGTH/ROWS;

    public static void spawnFood(GraphicsContext gc){
        Image strawberryUwu = new Image("morango.png");

        gc.drawImage(strawberryUwu,  SQUARE_LENGTH * generateCoordinate(), SQUARE_LENGTH * generateCoordinate(), SQUARE_LENGTH, SQUARE_LENGTH);

    }

    public static int generateCoordinate(){
        int coordinate;
        int randomNum = (int) (Math.random() * ROWS);

        if(randomNum > 0 && randomNum < SQUARE_LENGTH - 1){
            coordinate = randomNum;
            return coordinate;
        } else {
            return generateCoordinate();
        }
    }

}