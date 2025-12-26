package puzzle.exceptions;

/**
 * Exception thrown when attempting to retrieve a tool from an empty box.
 * This exception is thrown when a box is opened but contains no SpecialTool.
 */
public class EmptyBoxException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * Creates a new EmptyBoxException with default message.
     */
    public EmptyBoxException() {
        super("BOX IS EMPTY! No SpecialTool found inside.");
    }
    
    /**
     * Creates a new EmptyBoxException with custom message.
     * @param message The custom error message
     */
    public EmptyBoxException(String message) {
        super(message);
    }
}
