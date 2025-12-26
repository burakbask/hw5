package puzzle.tools;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;
import puzzle.entities.FixedBox;
import puzzle.exceptions.UnmovableFixedBoxException;

/**
 * A tool that flips a box upside down.
 * The chosen box's top side becomes its new bottom side, and vice versa.
 * Cannot be used on FixedBoxes.
 */
public class BoxFlipper extends SpecialTool {
    
    /**
     * Constructor for BoxFlipper.
     */
    public BoxFlipper() {
        super("BoxFlipper");
    }
    
    /**
     * Flips the specified box upside down.
     * @param grid The BoxGrid containing the box
     * @param targetLetter Not used for this tool
     * @param params params[0] = row, params[1] = col
     */
    @Override
    public void use(BoxGrid grid, char targetLetter, int... params) {
        if (params.length < 2) {
            System.out.println("Error: BoxFlipper requires row and column.");
            return;
        }
        
        int row = params[0];
        int col = params[1];
        
        Box box = grid.getBox(row, col);
        
        if (box == null) {
            System.out.println("Error: Invalid box location.");
            return;
        }
        
        // Check if it's a FixedBox - throw exception
        if (box instanceof FixedBox) {
            try {
                throw new UnmovableFixedBoxException("Cannot flip a FixedBox!");
            } catch (UnmovableFixedBoxException e) {
                System.out.println("EXCEPTION: " + e.getMessage() + " Turn wasted.");
                return;
            }
        }
        
        // Flip the box (swap top and bottom)
        box.flip();
        
        System.out.println("The chosen box on location R" + (row + 1) + "-C" + (col + 1) + 
                          " has been flipped upside down.");
    }
    
    @Override
    public String getUsageDescription() {
        return "Enter the box location to flip (e.g., R3-C3)";
    }
}
