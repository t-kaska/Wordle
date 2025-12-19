package io;

import model.GameResult;

import java.io.*;
import java.nio.file.*;

public class Stats {

    private static final String FILE = "stats.csv";

    public void record(GameResult result) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(result.toCsv() + "\n");
        } catch (IOException ignored) {}
    }

    public void print(String username) {
        int games = 0;
        int wins = 0;
        int totalAttempts = 0;

        try {
            for (String line : Files.readAllLines(Paths.get(FILE))) {
                String[] p = line.split(",");
                if (p.length == 4 && p[0].equals(username)) {
                    games++;
                    totalAttempts += Integer.parseInt(p[2]); // always count attempts
                    if (p[3].equals("win")) {
                        wins++;
                    }
                }
            }
        } catch (IOException ignored) {}

        double avg = games > 0 ? (double) totalAttempts / games : 0.0;

        System.out.println("Stats for " + username + ":");
        System.out.println("Games played: " + games);
        System.out.println("Games won: " + wins);
        System.out.println("Average attempts per game: " + String.format("%.1f", avg));
    }
}
