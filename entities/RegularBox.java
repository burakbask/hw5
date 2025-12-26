package puzzle.entities;

import puzzle.tools.*;

/**
 * A simple box that may or may not contain a SpecialTool.
 * Has a 75% chance of containing a SpecialTool.
 * Has an 85% chance of being generated in the grid.
 * Each tool has a 15% chance of being generated (5 tools * 15% = 75%).
 */
public class RegularBox extends Box {
    
    /**
     * Default constructor - randomly decides if box contains a tool.
     */
    public RegularBox() {
        super();
        generateTool();
    }
    
    /**
     * Constructor with predefined surfaces.
     * @param surfaces The surface letters to copy
     */
    public RegularBox(char[] surfaces) {
        super(surfaces);
        generateTool();
    }
    
    /**
     * Generates a random tool for the box.
     * 75% chance of containing a tool (each tool has 15% chance).
     * 25% chance of being empty.
     */
    private void generateTool() {
        int chance = random.nextInt(100);
        
        if (chance < 15) {
            // 0-14: PlusShapeStamp (15%)
            containedTool = new PlusShapeStamp();
        } else if (chance < 30) {
            // 15-29: MassRowStamp (15%)
            containedTool = new MassRowStamp();
        } else if (chance < 45) {
            // 30-44: MassColumnStamp (15%)
            containedTool = new MassColumnStamp();
        } else if (chance < 60) {
            // 45-59: BoxFlipper (15%)
            containedTool = new BoxFlipper();
        } else if (chance < 75) {
            // 60-74: BoxFixer (15%)
            containedTool = new BoxFixer();
        } else {
            // 75-99: Empty (25%)
            containedTool = null;
        }
    }
    
    @Override
    public String getTypeString() {
        return "R";
    }
}
