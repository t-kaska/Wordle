package model;

public class PlayerStats {
    private final int gamesPlayed;
    private final int gamesWon;
    private final double averageAttempts;

    public PlayerStats(int gamesPlayed, int gamesWon, double averageAttempts) {
        this.gamesPlayed = gamesPlayed;
        this.gamesWon = gamesWon;
        this.averageAttempts = averageAttempts;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getGamesWon() {
        return gamesWon;
    }

    public double getAverageAttempts() {
        return averageAttempts;
    }
}
