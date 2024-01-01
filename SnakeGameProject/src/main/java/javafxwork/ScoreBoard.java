package javafxwork;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ScoreBoard {

    ArrayList<Entry> entries;
    private FileReader fileReader; //put this is readScoreBoard

    ScoreBoard() { //this whole thing is overly complicated I will try to change it.
        this.entries = new ArrayList<>();


        try { //This obviously only works on my computer, but I couldn't make it work with anything else
            //someone plz fix
            fileReader = new FileReader("HighScores.txt");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        getScoresArray();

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

    public void getScoresArray() {
        String scoresAsString = readScoreBoard();
        scoresAsString = scoresAsString.trim();

        String[] scores = (scoresAsString.split("\\r?\\n")); // splits at new line



        //ArrayList<Integer> integerScores = new ArrayList<Integer>(4); // *cries*
        String [] NameAndScore = new String[2];

        for (String score : scores) {
            NameAndScore = score.split(",");
            if (!score.isEmpty()) {
                int intScore = Integer.parseInt(NameAndScore[1]);
                entries.add(new Entry(NameAndScore[0],intScore));

                //integerScores.add(Integer.parseInt(score));
            }
        }

    }

    public boolean checkScore(int newScore) {
        boolean highScore = false;



        for (int i = 0; i < entries.size(); i++) { //Could probably be made into a while loop
            int currentScore = entries.get(i).getScore(); //Holy Fuck I love myself

            if (newScore >= currentScore) {
                highScore = true;
                entries.add(i, new Entry(StartScreen.username,newScore));
                updateHighScores();
                break; //*GASP*
            }
        }
        return highScore;
    }
}
