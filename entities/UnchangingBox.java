package puzzle.entities;

import puzzle.tools.*;

/**
 * A box that cannot be re-stamped with any other letter on any of its sides.
 * Once generated, no letters on its sides can be changed by any SpecialTool.
 * Guaranteed to contain a SpecialTool (100% chance).
 * Has a 10% chance of being generated in the grid.
 * Each tool has a 20% chance of being generated (5 tools * 20% = 100%).
 */
public class UnchangingBox extends Box {
    
    /**
     * Default constructor - always contains a tool.
     */
    public UnchangingBox() {
        super();
        generateTool();
    }
    
    /**
     * Constructor with predefined surfaces.
     * @param surfaces The surface letters to copy
     */
    public UnchangingBox(char[] surfaces) {
        super(surfaces);
        generateTool();
    }
    
    /**
     * Generates a random tool for the box.
     * 100% chance of containing a tool (each tool has 20% chance).
     */
    private void generateTool() {
        int chance = random.nextInt(100);
        
        if (chance < 20) {
            // 0-19: PlusShapeStamp (20%)
            containedTool = new PlusShapeStamp();
        } else if (chance < 40) {
            // 20-39: MassRowStamp (20%)
            containedTool = new MassRowStamp();
        } else if (chance < 60) {
            // 40-59: MassColumnStamp (20%)
            containedTool = new MassColumnStamp();
        } else if (chance < 80) {
            // 60-79: BoxFlipper (20%)
            containedTool = new BoxFlipper();
        } else {
            // 80-99: BoxFixer (20%)
            containedTool = new BoxFixer();
        }
    }
    
    /**
     * UnchangingBox cannot be stamped with new letters.
     * @return false
     */
    @Override
    public boolean canBeStamped() {
        return false;
    }
    
    /**
     * UnchangingBox cannot be stamped - operation does nothing.
     * @param letter The letter (ignored)
     * @return false
     */
    @Override
    public boolean stamp(char letter) {
        // Cannot change letters on UnchangingBox
        return false;
    }
    
    /**
     * UnchangingBox top surface cannot be changed directly either.
     * @param letter The letter (ignored)
     */
    @Override
    public void setTopSurface(char letter) {
        // Do nothing - letters cannot be changed
    }
    
    @Override
    public String getTypeString() {
        return "U";
    }
}
