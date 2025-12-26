package puzzle.tools;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;

/**
 * A tool that re-stamps all boxes in an entire row to the target letter.
 * UnchangingBoxes and FixedBoxes in the row will not be affected.
 */
public class MassRowStamp extends SpecialTool {
    
    /**
     * Constructor for MassRowStamp.
     */
    public MassRowStamp() {
        super("MassRowStamp");
    }
    
    /**
     * Stamps all stampable boxes in the specified row with the target letter.
     * @param grid The BoxGrid to apply the effect on
     * @param targetLetter The letter to stamp
     * @param params params[0] = row index (0-7)
     */
    @Override
    public void use(BoxGrid grid, char targetLetter, int... params) {
        if (params.length < 1) {
            System.out.println("Error: MassRowStamp requires a row number.");
            return;
        }
        
        int rowIndex = params[0];
        
        // Validate row index
        if (rowIndex < 0 || rowIndex >= 8) {
            System.out.println("Error: Invalid row index. Must be between 1 and 8.");
            return;
        }
        
        // Stamp all boxes in the row
        for (int col = 0; col < 8; col++) {
            Box box = grid.getBox(rowIndex, col);
            if (box != null && box.canBeStamped()) {
                box.stamp(targetLetter);
            }
        }
        
        System.out.println("All boxes in row R" + (rowIndex + 1) + 
                          " have been stamped to letter \"" + targetLetter + "\".");
    }
    
    @Override
    public String getUsageDescription() {
        return "Enter the row number (1-8)";
    }
}
