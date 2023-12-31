package javafxwork;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ScoreBoard {

    ArrayList<Entry> entries;
    private FileReader fileReader;

    ScoreBoard() { //this whole thing is overly complicated I will try to change it.

        try { //This obviously only works on my computer but I couldn't make it work with anything else
            //someone plz fix
            fileReader = new FileReader("C:\\Users\\kakan\\Desktop\\alucard\\miniprojectsnake\\SnakeGameProject\\src\\main\\resources\\HighScores.txt");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }


    }

    public void updateHighScores(ArrayList<Integer> scoresArrayList) {
        try { // someone with a brain put this in the constructor
            FileWriter fileWriter = new FileWriter("C:\\Users\\kakan\\Desktop\\alucard\\miniprojectsnake\\SnakeGameProject\\src\\main\\resources\\HighScores.txt");

            for (int score : scoresArrayList) {

                fileWriter.write(score + "\n");

            }
            fileWriter.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readScoreBoard() {
        String scores = "";

        try {

            int input = this.fileReader.read();

            while (input != -1) {

                scores = scores + (char) input;
                input = this.fileReader.read();

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return scores;
    }

    public ArrayList<Integer> getScoresArray() {
        String scoresAsString = readScoreBoard();
        scoresAsString = scoresAsString.trim();

        String[] scores = (scoresAsString.split("\\r?\\n")); // splits at new line

        git 

        ArrayList<Integer> integerScores = new ArrayList<Integer>(4); // *cries*

        for (String score : scores) {
            if (!score.isEmpty()) {

                integerScores.add(Integer.parseInt(score));
            }
        }
        return integerScores;
    }

    public boolean checkScore(int newScore) {
        boolean highScore = false;

        ArrayList<Integer> integerScores = getScoresArray();

        for (int i = 0; i < integerScores.size(); i++) { //Could probably be made into a while loop

            if (newScore > integerScores.get(i)) {
                highScore = true;
                integerScores.add(i, newScore);
                updateHighScores(integerScores);
                break; //*GASP*
            }
        }
        return highScore;
    }
}
