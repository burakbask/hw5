package puzzle.tools;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;

/**
 * A tool that re-stamps 5 boxes in a plus shape to the target letter.
 * The center box and its upper, lower, left, and right neighbors are stamped.
 */
public class PlusShapeStamp extends SpecialTool {
    
    /**
     * Constructor for PlusShapeStamp.
     */
    public PlusShapeStamp() {
        super("PlusShapeStamp");
    }
    
    /**
     * Stamps the center box and its 4 adjacent neighbors with the target letter.
     * @param grid The BoxGrid to apply the effect on
     * @param targetLetter The letter to stamp
     * @param params params[0] = centerRow, params[1] = centerCol
     */
    @Override
    public void use(BoxGrid grid, char targetLetter, int... params) {
        if (params.length < 2) {
            System.out.println("Error: PlusShapeStamp requires center row and column.");
            return;
        }
        
        int centerRow = params[0];
        int centerCol = params[1];
        
        // Offsets for plus shape: center, up, down, left, right
        int[][] offsets = {{0, 0}, {-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        for (int[] offset : offsets) {
            int row = centerRow + offset[0];
            int col = centerCol + offset[1];
            
            // Check if within grid bounds
            if (row >= 0 && row < 8 && col >= 0 && col < 8) {
                Box box = grid.getBox(row, col);
                if (box != null && box.canBeStamped()) {
                    box.stamp(targetLetter);
                }
            }
        }
        
        System.out.println("Top sides of the chosen box (R" + (centerRow + 1) + "-C" + (centerCol + 1) + 
                          ") and its surrounding boxes have been stamped to letter \"" + targetLetter + "\".");
    }
    
    @Override
    public String getUsageDescription() {
        return "Enter the center box location (e.g., R3-C3)";
    }
}
