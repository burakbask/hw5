package puzzle.tools;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;

/**
 * A tool that re-stamps all boxes in an entire column to the target letter.
 * UnchangingBoxes and FixedBoxes in the column will not be affected.
 */
public class MassColumnStamp extends SpecialTool {
    
    /**
     * Constructor for MassColumnStamp.
     */
    public MassColumnStamp() {
        super("MassColumnStamp");
    }
    
    /**
     * Stamps all stampable boxes in the specified column with the target letter.
     * @param grid The BoxGrid to apply the effect on
     * @param targetLetter The letter to stamp
     * @param params params[0] = column index (0-7)
     */
    @Override
    public void use(BoxGrid grid, char targetLetter, int... params) {
        if (params.length < 1) {
            System.out.println("Error: MassColumnStamp requires a column number.");
            return;
        }
        
        int colIndex = params[0];
        
        // Validate column index
        if (colIndex < 0 || colIndex >= 8) {
            System.out.println("Error: Invalid column index. Must be between 1 and 8.");
            return;
        }
        
        // Stamp all boxes in the column
        for (int row = 0; row < 8; row++) {
            Box box = grid.getBox(row, colIndex);
            if (box != null && box.canBeStamped()) {
                box.stamp(targetLetter);
            }
        }
        
        System.out.println("All boxes in column C" + (colIndex + 1) + 
                          " have been stamped to letter \"" + targetLetter + "\".");
    }
    
    @Override
    public String getUsageDescription() {
        return "Enter the column number (1-8)";
    }
}
