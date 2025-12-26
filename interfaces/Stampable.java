package puzzle.interfaces;

/**
 * Interface for objects whose surfaces can be stamped with letters.
 * Implemented by Box types that allow letter modification.
 */
public interface Stampable {
    
    /**
     * Stamps a new letter on the top surface of the object.
     * @param letter The letter to stamp (A-H)
     * @return true if stamping was successful, false if the object cannot be stamped
     */
    boolean stamp(char letter);
    
    /**
     * Checks if this object can be stamped with new letters.
     * @return true if the object can be stamped, false otherwise
     */
    boolean canBeStamped();
}
