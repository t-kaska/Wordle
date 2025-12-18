package model;

public class GameResult {
    private final String username;
    private final String word;
    private final int attempts;
    private final boolean won;

    public GameResult(String username, String word, int attempts, boolean won) {
        this.username = username;
        this.word = word;
        this.attempts = attempts;
        this.won = won;
    }

    public String toCsv() {
        return username + "," + word + "," + attempts + "," + (won ? "win" : "loss");
    }
}
