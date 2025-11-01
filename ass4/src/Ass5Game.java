//211721477 Omri Nahum
import Game.Game;

/**
 * This class serves as the entry point for running the game "Ass4Game".
 * It creates an instance of the Game.Game class, initializes it, and starts the game loop.
 */
public class Ass4Game {

    /**
     * The main method initializes and runs the game.
     *
     * @param args command-line arguments (not used in this application)
     */
    public static void main(String[] args) {
        Game game = new Game();
        // Initialize the game: create blocks, paddle, ball, etc.
        game.initialize();
        // Run the game loop
        game.run();
    }
}