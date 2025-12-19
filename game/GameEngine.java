package game;

import io.Stats;
import io.WordReader;
import model.GameResult;

import java.util.*;

public class GameEngine {

    private final Scanner scanner;
    private final List<String> words;
    private final String secretWord;
    private final Set<Character> remainingLetters;
    private String username; // fix

    public GameEngine(String[] args) {
        this.scanner = new Scanner(System.in);
        this.words = new WordReader().read();
        this.secretWord = selectSecretWord(args);
        this.remainingLetters = initRemainingLetters();
        this.username = null;
    }

    public void run() {
        if (secretWord == null) {
            exitPrompt();
            return;
        }

        this.username = promptUsername(); // fix

        System.out.println("Welcome to Wordle! Guess the 5-letter word.");

        int attempts = 0;
        boolean won = false;

        while (attempts < 6) {
            System.out.print("Enter your guess:  ");
            if (!scanner.hasNextLine()) {
                return; // nice EOF
            }
            String guess = scanner.nextLine().trim();

            if (guess.length() != 5) {
                System.out.println("Your guess must be exactly 5 letters long.");
                continue;
            }
            if (!guess.matches("[a-z]+")) {
                System.out.println("Your guess must only contain lowercase letters.");
                continue;
            }
            if (!words.contains(guess)) {
                System.out.println("Word not in list. Please enter a valid word.");
                continue;
            }

            attempts++;


            if (guess.equals(secretWord)) {
                System.out.println("Congratulations! You've guessed the word correctly.");
                won = true;
                break;
            }
            printFeedback(guess);
            printRemainingLetters();
            System.out.println("Attempts remaining: " + (6 - attempts));
        }

        if (!won) {
            System.out.println("Game over. The correct word was: " + secretWord);
        }

        new Stats().record(new GameResult(username, secretWord, attempts, won));
        showStatsPrompt();
        return;
    }

    private String promptUsername() {
        System.out.print("Enter your username: ");
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    private String selectSecretWord(String[] args) {
        if (words.isEmpty()) return null;
        try {
            int idx = Integer.parseInt(args[0]);
            if (idx >= 0 && idx < words.size()) return words.get(idx);
        } catch (Exception ignored) {}
        return null;
    }

    private Set<Character> initRemainingLetters() {
        Set<Character> set = new LinkedHashSet<>();
        for (char c = 'A'; c <= 'Z'; c++) set.add(c);
        return set;
    }

    private void printFeedback(String guess) {
        char[] res = new char[5];
        boolean[] used = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                res[i] = 'G';
                used[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (res[i] == 'G') continue;
            for (int j = 0; j < 5; j++) {
                if (!used[j] && guess.charAt(i) == secretWord.charAt(j)) {
                    res[i] = 'Y';
                    used[j] = true;
                    break;
                }
            }
            if (res[i] == 0) res[i] = 'W';
        }

        System.out.print("Feedback: ");
        for (int i = 0; i < 5; i++) {
            char c = Character.toUpperCase(guess.charAt(i));
            if (!secretWord.contains(String.valueOf(guess.charAt(i)))) {
                remainingLetters.remove(c);
            }
            if (res[i] == 'G') System.out.print("\u001B[32m" + c + "\u001B[0m");
            else if (res[i] == 'Y') System.out.print("\u001B[33m" + c + "\u001B[0m");
            else System.out.print("\u001B[37m" + c + "\u001B[0m");
        }
        System.out.println();
    }

    private void printRemainingLetters() {
        System.out.print("Remaining letters: ");
        Iterator<Character> it = remainingLetters.iterator();
        while (it.hasNext()) {
            System.out.print(it.next());
            if (it.hasNext()) System.out.print(" ");
        }
        System.out.println();
    }

    private void showStatsPrompt() {
        System.out.print("Do you want to see your stats? (yes/no): ");
        if (!scanner.hasNextLine()) return;
        if (scanner.nextLine().trim().equals("yes")) {
            new Stats().print(username);
        }
    }

    private void exitPrompt() {
        System.out.println("Press Enter to exit...");
        if (scanner.hasNextLine()) scanner.nextLine();
    }
}
