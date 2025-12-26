package puzzle.tools;

import puzzle.entities.BoxGrid;

/**
 * Abstract base class for all special tools in the game.
 * Tools are found inside boxes and provide various abilities to manipulate the grid.
 * Each tool has a 15% chance in RegularBoxes and 20% chance in UnchangingBoxes.
 */
public abstract class SpecialTool {
    
    /** The name of the tool */
    protected String toolName;
    
    /**
     * Constructor for SpecialTool.
     * @param name The name of the tool
     */
    public SpecialTool(String name) {
        this.toolName = name;
    }
    
    /**
     * Gets the name of the tool.
     * @return The tool name
     */
    public String getToolName() {
        return toolName;
    }
    
    /**
     * Abstract method to use the tool on the grid.
     * Each tool type implements its own effect.
     * @param grid The BoxGrid to apply the effect on
     * @param targetLetter The target letter of the game (for stamp tools)
     * @param params Additional parameters needed for the tool (row, col, etc.)
     */
    public abstract void use(BoxGrid grid, char targetLetter, int... params);
    
    /**
     * Gets a description of how to use this tool.
     * @return Usage description
     */
    public abstract String getUsageDescription();
    
    @Override
    public String toString() {
        return toolName;
    }
}
