package puzzle.interfaces;

import puzzle.exceptions.UnmovableFixedBoxException;

/**
 * Interface for objects that can be rolled in a direction.
 * Implemented by Box types that support rolling mechanics.
 */
public interface Rollable {
    
    /**
     * Direction constants for rolling
     */
    int UP = 0;
    int DOWN = 1;
    int LEFT = 2;
    int RIGHT = 3;
    
    /**
     * Rolls the object in the specified direction.
     * @param direction The direction to roll (UP, DOWN, LEFT, RIGHT)
     * @throws UnmovableFixedBoxException if the object cannot be rolled
     */
    void roll(int direction) throws UnmovableFixedBoxException;
    
    /**
     * Checks if this object can be rolled.
     * @return true if the object can be rolled, false otherwise
     */
    boolean canRoll();
}
