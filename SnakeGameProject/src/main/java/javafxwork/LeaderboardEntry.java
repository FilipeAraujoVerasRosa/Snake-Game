package javafxwork;

//This class is responsible to retain the information from the users
//The information will be used later in the Scoreboard
public class LeaderboardEntry {

    //Attributes
    private final String name;
    private final int score;

    //Constructor
    public LeaderboardEntry(String name, int score) {
        this.name = name;
        this.score = score;
    }

    //Getter methods
    public String getName() {
        return this.name;
    }

    public int getScore() {
        return this.score;
    }

    //toString method
    public String toString() {

        return this.name + " = " + this.getScore();
    }
}
