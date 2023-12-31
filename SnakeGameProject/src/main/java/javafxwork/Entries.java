package javafxwork;

public class Entries {
    private final String name;
    private final int score;

    public Entries(String name,int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return this.name;
    }

    public int getScore() {
        return this.score;
    }

}
