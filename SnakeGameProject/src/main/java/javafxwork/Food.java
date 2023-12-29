package javafxwork;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

//This class is responsible to create and draw the food in our game
public class Food {

    // Global variables that will define the food coordinates
    public static int foodX;
    public static int foodY;
    public static final int SQUARE_LENGTH = Background.SCENE_LENGTH/Background.ROWS;

    public static int generateCoordinates() {

        int coordinate;

        //Math.random will create a random double from 0 to 1
        //Multiplying by the rows, will make the range from 0 to 20
        int randomNum = (int) (Math.random() * Background.ROWS);

        //The if statement will ensure that the coordinates are within our desired range
        if(randomNum > 0 && randomNum < SQUARE_LENGTH - 1) {

            //If the conditional is met, we assign the coordinate to the random number
            //and return this value
            coordinate = randomNum;
            return coordinate;

        } else {

            //If the condition isn't met, we call the method again
            //This will run until the method finds an acceptable value
            return generateCoordinates();

        }
    }

    //Assigns the values for the global variables
    public static void generateFoodCoordinates() {
        foodX = generateCoordinates() * SQUARE_LENGTH;
        foodY = generateCoordinates() * SQUARE_LENGTH;
    }

    public static void spawnNewFood(GraphicsContext gc) {
        // As long as the game runs, the food should be spawned
        if (!Game.gameOver) {

            //Create an image with the png we added in our resources
            Image strawberryUwu = new Image("morango.png");

            //Adding the image to our canvas in the specified position (foodX, foodY)
            // and with a square size
            gc.drawImage(strawberryUwu, foodX, foodY, SQUARE_LENGTH, SQUARE_LENGTH);

        }
    }

    public static void correctFoodSpawn(Snake snake, GraphicsContext gc) {
        boolean foodOnSnake = false;

        do {

//            foodOnSnake = false;
            generateFoodCoordinates();

            for (SnakePart body: snake.getSnakeParts()) {

                if(body.getTranslateX() == foodX && body.getTranslateY() == foodY) {
                    foodOnSnake = true;
                }
            }

        } while (foodOnSnake);
        spawnNewFood(gc);
    }
}