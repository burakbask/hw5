package puzzle;

import puzzle.core.BoxPuzzle;

/**
 * Main entry point for the Box Top Side Matching Puzzle App.
 * This class contains only the main method which initializes and starts the game.
 * 
 * @author CENG211 Homework 4
 * @version 1.0
 */
public class BoxPuzzleApp {
    
    /**
     * Main method - entry point of the application.
     * Creates a BoxPuzzle object and starts the game.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create and start the game
        BoxPuzzle game = new BoxPuzzle();
        game.play();
    }
}
