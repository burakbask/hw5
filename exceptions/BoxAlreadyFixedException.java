package puzzle.exceptions;

/**
 * Exception thrown when attempting to fix an already fixed box.
 * This exception is thrown when BoxFixer tool is used on a FixedBox.
 */
public class BoxAlreadyFixedException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Creates a new BoxAlreadyFixedException with default message.
     */
    public BoxAlreadyFixedException() {
        super("This box is already fixed! Cannot fix it again.");
    }
    
    /**
     * Creates a new BoxAlreadyFixedException with custom message.
     * @param message The custom error message
     */
    public BoxAlreadyFixedException(String message) {
        super(message);
    }
}
