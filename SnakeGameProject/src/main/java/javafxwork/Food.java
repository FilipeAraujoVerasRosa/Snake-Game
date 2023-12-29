package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

//This class is responsible to create and draw the food in our game
public class Food {

    // Global variables that will define the food coordinates
    public static int foodX;
    public static int foodY;
    public static final int SQUARE_LENGTH = Background.SCENE_LENGTH/Background.ROWS;


    public static int generateCoordinate() {
        int coordinate;
        int randomNum = (int) (Math.random() * Background.ROWS);
        //math.random creates a random double from 0 to 1
        //generates a random integer from 0 to 20

        if(randomNum > 0 && randomNum < SQUARE_LENGTH - 1) {
            coordinate = randomNum;
            return coordinate;
            //returns the number created if it is >0 and <19 (cant be 19)

        } else {
            return generateCoordinate();
            //if the number is 0 or >19 than generate a new number

        }

    }

    public static void generateFoodCoordinates() {
        foodX = generateCoordinate() * SQUARE_LENGTH;
        foodY = generateCoordinate() * SQUARE_LENGTH;
    }

    public static void spawnNewFood(GraphicsContext gc) { // created this,so we have a method for spawning food without generating new coordinates
        if (!Game.gameOver) {           // new coords are being created through correctFoodSpawn();
            Image strawberryUwu = new Image("morango.png"); // so this is basically reused code from previous methods, with adjustments

            gc.drawImage(strawberryUwu, foodX, foodY, SQUARE_LENGTH, SQUARE_LENGTH);

        }
    }


    public static void correctFoodSpawn(Snake snake, GraphicsContext gc) {
        boolean foodOnSnake;

        do {
            foodOnSnake = false;
            generateFoodCoordinates();

            for (int i = 0; i < snake.getSnakeParts().size(); i++) {
                if(snake.getSnakeParts().get(i).getTranslateX() == Food.foodX && snake.getSnakeParts().get(i).getTranslateY() == Food.foodY) {
                    foodOnSnake = true;
                }
            }
        } while (foodOnSnake);
        spawnNewFood(gc);
    }

}