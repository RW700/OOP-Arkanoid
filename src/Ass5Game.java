import game.core.Game;

/**
 * The Ass3Game class serves as the entry point for the game application.
 * It initializes and starts the game loop.
 */
public class Ass5Game {

    /**
     * The main method serves as the entry point for the application.
     * It creates a new game instance, initializes it, and starts the game loop.
     *
     * @param args Command-line arguments (not used in this application).
     */
    public static void main(String[] args) {
        // Create a new game instance
        Game game = new Game();

        // Initialize the game
        game.initialize();

        // Start the game loop
        game.run();
    }
}
