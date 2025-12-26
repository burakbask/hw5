package puzzle.exceptions;

/**
 * Exception thrown when attempting to move or roll a FixedBox.
 * FixedBoxes cannot be rolled in any direction and block the domino effect.
 */
public class UnmovableFixedBoxException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Creates a new UnmovableFixedBoxException with default message.
     */
    public UnmovableFixedBoxException() {
        super("This box is fixed and cannot be moved!");
    }
    
    /**
     * Creates a new UnmovableFixedBoxException with custom message.
     * @param message The custom error message
     */
    public UnmovableFixedBoxException(String message) {
        super(message);
    }
}
