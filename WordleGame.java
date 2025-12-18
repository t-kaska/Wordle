import game.GameEngine;

public class WordleGame {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a number as command line argument");
            return;
        }
        new GameEngine(args).run();
    }
}
