package javafxwork;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ScoreBoard {

    private final ArrayList<Entry> entries;

    ScoreBoard() { //this whole thing is overly complicated I will try to change it.
        this.entries = new ArrayList<>();

        fillScoresArray(); //Fills the scores array. Can probably be improved

    }

    public ArrayList<Entry> getEntries() {
        return this.entries;
    }

    public void updateHighScores() {
        try { // someone with a brain put this in the constructor
            FileWriter fileWriter = new FileWriter("HighScores.txt");

            for (Entry entry : entries) {
                String name = entry.getName();
                int score = entry.getScore();

                fileWriter.write(name + "," + score + "\n");

            }
            fileWriter.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readScoreBoard() {
        String scores = "";

        try {
            //Put this here because Francisco said that you should avoid making attributes if you can
            FileReader fileReader = new FileReader("HighScores.txt");

            int input = fileReader.read();

            while (input != -1) {

                scores = scores + (char) input;
                input = fileReader.read();

            }
            fileReader.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return scores;
    }

    public void fillScoresArray() {
        String scoresAsString = readScoreBoard();
        scoresAsString = scoresAsString.trim();

        String[] scores = (scoresAsString.split("\\r?\\n")); // splits at new line

        String [] NameAndScore;

        for (String score : scores) {
            NameAndScore = score.split(",");
            if (!score.isEmpty()) {
                int intScore = Integer.parseInt(NameAndScore[1]);
                entries.add(new Entry(NameAndScore[0],intScore));
            }
        }
    }

    public void checkScore(int newScore) {

        for (int i = 0; i < entries.size(); i++) { //Could probably be made into a while loop
            int currentScore = entries.get(i).getScore(); //Holy Fuck I love myself

            if (newScore >= currentScore) {
                entries.add(i, new Entry(StartScreen.username,newScore));
                updateHighScores();
                break; //*GASP*
            }
        }
    }
}
