package com.example.killme;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Food {


    public static double foodLocationX;
    public static double foodLocationY;

    public static final int SQUARE_LENGTH = Background.SCENE_LENGTH/Background.ROWS;

    public static void spawnFood(GraphicsContext gc) {
        Image strawberryUwu = new Image("morango.png");

        //creates an image based on an image saved on our resources



        double foodX = getX();
        double foodY = getY();

        foodLocationX = foodX * SQUARE_LENGTH;
        foodLocationY = foodY * SQUARE_LENGTH;




        gc.drawImage(strawberryUwu, foodLocationX, foodLocationY, SQUARE_LENGTH, SQUARE_LENGTH);


        //draws the image using the image, two coordinates and size in terms of x and y axis
    }

    public static double getX() {
        return generateCoordinate();
    }
    public static double getY() {
        return generateCoordinate();
    }
    public void removeFood (Image strawberry) {

    }



    public static double generateCoordinate() {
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

}