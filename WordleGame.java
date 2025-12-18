import game.GameEngine;

public class WordleGame {

    public static void main(String[] args) {

        // No arguments
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument");
            return;
        }

        // Not a number
        try {
            Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid command-line argument. Please launch with a valid number.");
            return;
        }

        // Numeric argument → ALWAYS start the game
        new GameEngine(args).run();
    }
}
