import game.GameEngine;
import io.WordReader;
import java.util.List;

public class WordleGame {

    public static void main(String[] args) {

        // Case 1: no arguments
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument");
            return;
        }

        int index;

        // Case 2: not a number
        try {
            index = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid command-line argument. Please launch with a valid number.");
            return;
        }

        // Read words ONLY to validate index
        List<String> words = new WordReader().read();

        // Case 3: index out of bounds or word list missing
        if (index < 0 || index >= words.size()) {
            System.out.println("Invalid command-line argument. Please launch with a valid number.");
            return;
        }

        // Case 4: valid → start game
        new GameEngine(args).run();
    }
}
