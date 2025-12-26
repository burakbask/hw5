package puzzle.entities;

import puzzle.exceptions.UnmovableFixedBoxException;
import puzzle.exceptions.EmptyBoxException;
import puzzle.tools.SpecialTool;

/**
 * A box that cannot be rolled in any direction.
 * Its top side stays the same at all times.
 * It prevents the domino effect from being transmitted past it.
 * Cannot contain a SpecialTool and is marked as empty from the start.
 * Has a 5% chance of being generated in the grid.
 */
public class FixedBox extends Box {
    
    /**
     * Default constructor - creates an empty, already-opened fixed box.
     */
    public FixedBox() {
        super();
        this.containedTool = null; // Never contains a tool
        this.opened = true; // Marked as empty from the start
    }
    
    /**
     * Constructor with predefined surfaces (used for BoxFixer tool).
     * @param surfaces The surface letters to copy
     */
    public FixedBox(char[] surfaces) {
        super(surfaces);
        this.containedTool = null; // Never contains a tool
        this.opened = true; // Marked as empty from the start
    }
    
    /**
     * FixedBox cannot be rolled - throws exception.
     * @param direction The direction (ignored)
     * @throws UnmovableFixedBoxException always thrown
     */
    @Override
    public void roll(int direction) throws UnmovableFixedBoxException {
        throw new UnmovableFixedBoxException();
    }
    
    /**
     * FixedBox cannot roll.
     * @return false
     */
    @Override
    public boolean canRoll() {
        return false;
    }
    
    /**
     * FixedBox cannot be stamped.
     * @return false
     */
    @Override
    public boolean canBeStamped() {
        return false;
    }
    
    /**
     * FixedBox cannot be stamped - operation does nothing.
     * @param letter The letter (ignored)
     * @return false
     */
    @Override
    public boolean stamp(char letter) {
        return false; // Cannot be stamped
    }
    
    /**
     * FixedBox never contains a tool.
     * @return null always
     * @throws EmptyBoxException always thrown
     */
    @Override
    public SpecialTool open() throws EmptyBoxException {
        throw new EmptyBoxException("FixedBox is always empty!");
    }
    
    /**
     * FixedBox never has a tool.
     * @return false
     */
    @Override
    public boolean hasTool() {
        return false;
    }
    
    /**
     * FixedBox cannot be flipped - does nothing.
     */
    @Override
    public void flip() {
        // Cannot flip a FixedBox - do nothing
    }
    
    @Override
    public String getTypeString() {
        return "X";
    }
    
    /**
     * FixedBox is always marked as opened/empty.
     * @return "O" always
     */
    @Override
    public String getContentMarker() {
        return "O"; // Always empty/opened
    }
}
