package javafxwork;

import javafx.scene.image.Image;

public class Food {

    public static int foodX;
    public static int foodY;
    public static final int SQUARE_LENGTH = Background.SCENE_LENGTH/Background.ROWS;

    public static void spawnFood() {
        if (!Game.gameOver) {
            Image strawberryUwu = new Image("morango.png");
            //creates an image based on an image saved on our resources


            foodX = generateCoordinate() * SQUARE_LENGTH;
            foodY = generateCoordinate() * SQUARE_LENGTH;

            Game.gc.drawImage(strawberryUwu, foodX, foodY, SQUARE_LENGTH, SQUARE_LENGTH);
            //draws the image using the image, two coordinates and size in terms of x and y axis
        }
    }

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

    public static void spawnNewFood() { // created this so we have a method for spawning food without generating new coordinates
        if (!Game.gameOver) {           // new coords are being created through correctFoodSpawn();
            Image strawberryUwu = new Image("morango.png"); // so this is basically reused code from previous methods, with adjustments

            Game.gc.drawImage(strawberryUwu, foodX, foodY, SQUARE_LENGTH, SQUARE_LENGTH);

        }
    }

    public static void foodCoordinates () { // created this for correctFoodSpawn() to get new x/y coords
        foodX = generateCoordinate() * SQUARE_LENGTH;
        foodY = generateCoordinate() * SQUARE_LENGTH;
    }


    public static void correctFoodSpawn() {
      boolean foodOnSnake;

      do {
          foodOnSnake = false;
          foodCoordinates();

          for(int i = 0; i < Snake.snakeParts.size(); i++) {
              if(Snake.snakeParts.get(i).getTranslateX() == Food.foodX && Snake.snakeParts.get(i).getTranslateY() == Food.foodY) {
                  foodOnSnake = true;
                  i = Snake.snakeParts.size() - 1; //break.. does anyone know how we can exit the loop when food is on snake in a different way?
              }
          }
      } while (foodOnSnake);
      spawnNewFood();
    }

}