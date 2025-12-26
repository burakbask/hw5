package puzzle.tools;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;
import puzzle.entities.FixedBox;
import puzzle.exceptions.BoxAlreadyFixedException;

/**
 * A tool that replaces a box with an identical FixedBox copy.
 * If the original box has a tool inside, it is removed from the game.
 * Cannot be used on boxes that are already FixedBoxes.
 */
public class BoxFixer extends SpecialTool {
    
    /**
     * Constructor for BoxFixer.
     */
    public BoxFixer() {
        super("BoxFixer");
    }
    
    /**
     * Replaces the specified box with a FixedBox copy.
     * @param grid The BoxGrid containing the box
     * @param targetLetter Not used for this tool
     * @param params params[0] = row, params[1] = col
     */
    @Override
    public void use(BoxGrid grid, char targetLetter, int... params) {
        if (params.length < 2) {
            System.out.println("Error: BoxFixer requires row and column.");
            return;
        }
        
        int row = params[0];
        int col = params[1];
        
        Box box = grid.getBox(row, col);
        
        if (box == null) {
            System.out.println("Error: Invalid box location.");
            return;
        }
        
        // Check if it's already a FixedBox - throw exception
        if (box instanceof FixedBox) {
            try {
                throw new BoxAlreadyFixedException();
            } catch (BoxAlreadyFixedException e) {
                System.out.println("EXCEPTION: " + e.getMessage() + " Turn wasted.");
                return;
            }
        }
        
        // Create a new FixedBox with the same surface letters
        FixedBox fixedCopy = new FixedBox(box.getSurfaces());
        
        // Replace the box in the grid
        grid.replaceBox(row, col, fixedCopy);
        
        System.out.println("The box on location R" + (row + 1) + "-C" + (col + 1) + 
                          " has been replaced with a FixedBox.");
    }
    
    @Override
    public String getUsageDescription() {
        return "Enter the box location to fix (e.g., R3-C3)";
    }
}
