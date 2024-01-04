package javafxwork;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

//This class is responsible for reading the high scores
// and adding them to the leaderboard
public class Leaderboard {

    //Attributes
    private final ArrayList<LeaderboardEntry> entries;

    //Constructor
    Leaderboard() {

        //Initializing the entry arraylist
        // and calling the fillScores method, which
        //will add the scores
        this.entries = new ArrayList<>();
        fillScoresArray();

    }

    //Getter method
    public ArrayList<LeaderboardEntry> getEntries() {
        return this.entries;
    }

    private void updateHighScores() {
        //Method to write the file with the new score.
        //We made it private to ensure that it has the right encapsulation.
        //In other words, only the object itself can update the scores,
        // and no one else

        try {
            FileWriter fileWriter = new FileWriter("HighScores.txt");

            for (LeaderboardEntry entry : entries) {
                String name = entry.getName();
                int score = entry.getScore();

                fileWriter.write(name + "," + score + "\n");

            }
            fileWriter.close();

        } catch (IOException e) {

            //This command will print the throwable
            // with details of the error, such as
            // the line number and the class where it happened
            e.printStackTrace();
        }
    }

    public String readScoreBoard() {
        //Reads the entire score board and returns it as a string

        String scores = "";

        try {
            //We're putting this here because Francisco said that
            // it is best to avoid making attributes
            FileReader fileReader = new FileReader("HighScores.txt");

            int input = fileReader.read();


            //While loops that makes the file reads the score
            // as long as there are scores
            //Once the file have read everything, then it returns
            // the -1 value
            while (input != -1) {

                scores = scores + (char) input;
                input = fileReader.read();

            }

            fileReader.close();

        } catch (IOException e) {
            e.printStackTrace();

        }
        return scores;
    }

    private void fillScoresArray() {
        //Creates the scoreboards entry's objects
        // and adds them to the Entry ArrayList
        String stringScore = readScoreBoard();

        // Splitting stringScores at every new line
        String[] scores = (stringScore.split("\\r?\\n"));

        String [] NameAndScore;

        //Splits the name from the score
        for (String score : scores) {
            NameAndScore = score.split(",");


            if (!score.isEmpty()) {
                // Takes the score string and parse it into integer
                int intScore = Integer.parseInt(NameAndScore[1]);

                //Creates a new scoreboard entry object with the name and the int score
                entries.add(new LeaderboardEntry(NameAndScore[0],intScore));

            }
        }
    }

    public void checkScorePosition(int newScore) {
        //Method to compare the entries and adds
        // the score in the right position
        // in the leaderboard

        //For loop to ensure the method will compare all entries
        for (int i = 0; i < entries.size(); i++) {
            int currentScore = entries.get(i).getScore();

            //If statement to check if the new score is higher than one of the
            // entries from the ArrayList
            //In case the new score is higher, then we call the
            // updateHighScore method
            if (newScore >= currentScore) {
                entries.add(i, new LeaderboardEntry(StartScene.username,newScore));
                updateHighScores();
                break;
            }
        }
    }
}
