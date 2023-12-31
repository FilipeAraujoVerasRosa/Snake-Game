package javafxwork;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;

public class Movement {

    //Attributes
    private final Snake KarlTheSnake;

    //Booleans that will be used for our movement
    // They were inspired by a code on YouTube.
    // However, they used boolean property and we opted to use just booleans.
    private boolean upPressed;
    private boolean leftPressed;
    private boolean downPressed;
    private boolean rightPressed;
    private boolean movementUp;
    private boolean movementDown;
    private boolean  movementLeft;
    private boolean movementRight;
    private Text score;
    private ScoreBoard scoreBoard;

    // Global variables that we'll use in this class
    public static Timeline timeline;
    public static int distance = Background.SQUARE_LENGTH;

    //Constructor
    Movement (Snake snake) {
        this.KarlTheSnake = snake;

        this.upPressed = false;
        this.leftPressed = false;
        this.downPressed = false;
        this.rightPressed = false;
        this.movementUp = false;
        this.movementDown = false;
        this.movementLeft = false;
        this.movementRight = false;

        this.score = new Text("0");
        this.scoreBoard = new ScoreBoard();
    }
    public void moveTheSnake(Stage gameWindow, Scene gameScene, AnchorPane anchorPane, GraphicsContext gc) {

        // Adding the snake in the anchor pane, so that it is shown to the player
        for (SnakePart snakeBlock : KarlTheSnake.getSnakeParts()) {
            anchorPane.getChildren().add(snakeBlock);
        }
        score.setX(185);
        score.setY(19);
        Font karl = new Font(20);
        score.setFont(karl);
        score.setFill(Color.DEEPPINK);

        anchorPane.getChildren().add(score);

        //Creating the timeline
        // It executes the code inside it every duration (300 milliseconds in our program)
        timeline = new Timeline(new KeyFrame(Duration.millis(300), new EventHandler<ActionEvent>() {

            //This method will check our booleans and then make our snake move based on their values
            public void handle(ActionEvent actionEvent) {

                int movementDuration = 1;

                //We call the self collision method in the timeline to ensure that
                // the snake isn't colliding with itself.
                // This will also ensure that the snake will die in case it collides
                // with its 5th body part (including the head).
                selfCollision(gameWindow);

                //This if statement will make the up-movement value 'true'
                // and other directions, 'false'
                if (upPressed) {

                    // The following commands will define the coordinates change.
                    // That is, to where and how long the snake should move
                    TranslateTransition moveUp = new TranslateTransition();
                    moveUp.setDuration(Duration.millis(movementDuration));
                    moveUp.setNode(KarlTheSnake.getSnakeHead());
                    moveUp.setFromX(KarlTheSnake.getSnakeHead().getTranslateX());
                    moveUp.setToY(KarlTheSnake.getSnakeHead().getTranslateY() - distance);
                    moveUp.setInterpolator(Interpolator.LINEAR);
                    moveUp.play();

                    //Changing the booleans value
                    movementUp = true;
                    movementRight = false;
                    movementLeft = false;
                    movementDown = false;
                    bodyMove(KarlTheSnake.getSnakeParts());

                }

                //The following if statement have the same logic as the previously explained
                //The difference between them is that the booleans will change based on pressed direction
                else if (leftPressed) {
                    TranslateTransition moveLeft = new TranslateTransition();
                    moveLeft.setDuration(Duration.millis(movementDuration));
                    moveLeft.setNode(KarlTheSnake.getSnakeHead());
                    moveLeft.setFromY(KarlTheSnake.getSnakeHead().getTranslateY());
                    moveLeft.setToX(KarlTheSnake.getSnakeHead().getTranslateX() - distance);
                    moveLeft.setInterpolator(Interpolator.LINEAR);
                    moveLeft.play();
                    movementLeft = true;
                    movementUp = false;
                    movementRight = false;
                    movementDown = false;
                    bodyMove(KarlTheSnake.getSnakeParts());
                }

                else if (downPressed) {

                    TranslateTransition moveDown = new TranslateTransition();
                    moveDown.setDuration(Duration.millis(movementDuration));
                    moveDown.setNode(KarlTheSnake.getSnakeHead());
                    moveDown.setFromX(KarlTheSnake.getSnakeHead().getTranslateX());
                    moveDown.setToY(KarlTheSnake.getSnakeHead().getTranslateY() + distance);
                    moveDown.setInterpolator(Interpolator.LINEAR);
                    moveDown.play();
                    movementDown = true;
                    movementUp = false;
                    movementRight = false;
                    movementLeft = false;
                    bodyMove(KarlTheSnake.getSnakeParts());
                }

                else if (rightPressed) {

                    TranslateTransition moveRight = new TranslateTransition();
                    moveRight.setDuration(Duration.millis(movementDuration));
                    moveRight.setNode(KarlTheSnake.getSnakeHead());
                    moveRight.setFromY(KarlTheSnake.getSnakeHead().getTranslateY());
                    moveRight.setToX(KarlTheSnake.getSnakeHead().getTranslateX() + distance);
                    moveRight.setInterpolator(Interpolator.LINEAR);
                    moveRight.play();
                    movementRight = true;
                    movementUp = false;
                    movementLeft = false;
                    movementDown = false;
                    bodyMove(KarlTheSnake.getSnakeParts());

                }

                //We call the collision methods to check if the snake has collided
                // with the walls.
                //We believe that this would be the best placement, as the snake
                //must first move before colliding with the wall
                collision(gameWindow,anchorPane, gc);

            }
        }));

        //These commands will make the timeline infinite
        timeline.setCycleCount(Animation.INDEFINITE);
        rightPressed = true;
        timeline.play();

        //Action event: based on user input, it will execute one of the switch statements
        gameScene.setOnKeyPressed(e -> {

            downPressed = false;
            rightPressed = false;
            leftPressed = false;
            upPressed = false;

            switch (e.getCode()) {

                //The if statements in these switch cases prevent the users
                // from doing a reversed action
                // E.g.: going up if they're already moving down
                case UP -> {

                    if (movementDown) {
                        upPressed = false;
                        downPressed = true;

                    } else {
                        upPressed = true;
                    }
                }

                case DOWN -> {
                    if (movementUp) {
                        downPressed = false;
                        upPressed = true;

                    } else {
                        downPressed = true;
                    }
                }

                case RIGHT -> {
                    if (movementLeft) {
                        rightPressed = false;
                        leftPressed = true;

                    } else {
                        rightPressed = true;
                    }
                }

                case LEFT -> {
                    if (movementRight) {
                        leftPressed = false;
                        rightPressed = true;

                    } else {
                        leftPressed = true;
                    }
                }

                default -> {
                    if (movementUp) {
                        upPressed = true;

                    } else if (movementDown) {
                        downPressed = true;

                    } else if (movementRight) {
                        rightPressed = true;

                    } else {
                        leftPressed = true;
                    }
                }
            }
        });

    }

    public void collision (Stage gameWindow, AnchorPane anchor, GraphicsContext gc) {

        // If statement that checks if the snake is inside the wall
        if (KarlTheSnake.getSnakeHead().getTranslateX() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || KarlTheSnake.getSnakeHead().getTranslateX() <= 0
           || KarlTheSnake.getSnakeHead().getTranslateY() >= Background.SCENE_LENGTH - Background.SQUARE_LENGTH
           || KarlTheSnake.getSnakeHead().getTranslateY() <= 0) {

            //In case, it is outside the wall. Then we:
            // 1 - change the gameOver boolean value
            // 2 - stop the timeline
            // 3 - set all movement booleans to 'false', to prevent issues in the next reincarnation of the snake
            // 4 - call the death method to display the death scene
            Game.gameOver = true;
            timeline.stop();
            scoreBoard.checkScore(this.KarlTheSnake.getCounter());
            downPressed = false;
            rightPressed = false;
            leftPressed = false;
            upPressed = false;
            Death.displayDeathScene(gameWindow);
        }

        //If statement that checks if the snake is colliding with the food
        // In case it does, then we call the "eatFood" method from Snake class
        if (KarlTheSnake.getSnakeHead().getTranslateX() == Food.foodX
                && KarlTheSnake.getSnakeHead().getTranslateY() == Food.foodY) {
            KarlTheSnake.eatFood(anchor, gc);
            //can this call the snake-grow method?

            this.score.setText(KarlTheSnake.getCounter() + "");
        }
    }


    public void selfCollision(Stage window) {

        // Variables to save the snake head position
        double headPositionX = KarlTheSnake.getSnakeHead().getTranslateX();
        double headPositionY = KarlTheSnake.getSnakeHead().getTranslateY();

        //The for loop will ensure that we can check the entire ArrayList
        //In other words, that we are checking if the head is colliding with any body part
        for (int i = 4; i < KarlTheSnake.getSnakeParts().size(); i++) {

            //Variables to save the snake body position
            double bodyPositionX = KarlTheSnake.getSnakeParts().get(i).getTranslateX();
            double bodyPositionY = KarlTheSnake.getSnakeParts().get(i).getTranslateY();

            //If statement that checks if the snake is colliding with itself
            if (bodyPositionX == headPositionX && bodyPositionY == headPositionY) {

                //Stopping the timeline to avoid having two timelines at the same time
                Game.gameOver = true;

                // Setting the gameOver boolean to 'true' so the game can rerun
                timeline.stop();

                // Setting all movement booleans to 'false', to prevent issues in the next game
                downPressed = false;
                rightPressed = false;
                leftPressed = false;
                upPressed = false;

                //Calling the death method to display the death scene
                Death.displayDeathScene(window);
            }
        }
    }

    public void bodyMove(ArrayList<SnakePart> snakeBodyList){

        //For loop that goes from the end of the list to the first element
        //With this logic, we can make the body parts follow their blocks in front of them,
        // and then create the desired movement
        for (int i = snakeBodyList.size() - 1; i > 0; i--) {

            double blockInFrontX = snakeBodyList.get(i-1).getTranslateX();
            double blockInFrontY = snakeBodyList.get(i-1).getTranslateY();

            snakeBodyList.get(i).setTranslateY(blockInFrontY);
            snakeBodyList.get(i).setTranslateX(blockInFrontX);

        }
    }
}