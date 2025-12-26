package puzzle.interfaces;

import puzzle.tools.SpecialTool;
import puzzle.exceptions.EmptyBoxException;

/**
 * Interface for objects that can be opened to retrieve contents.
 * Implemented by Box types that may contain SpecialTools.
 */
public interface Openable {
    
    /**
     * Opens the object and retrieves its contents.
     * @return The SpecialTool inside, or null if empty
     * @throws EmptyBoxException if the box is empty
     */
    SpecialTool open() throws EmptyBoxException;
    
    /**
     * Checks if this object has already been opened.
     * @return true if already opened, false otherwise
     */
    boolean isOpened();
    
    /**
     * Checks if this object contains a tool.
     * @return true if contains a tool, false otherwise
     */
    boolean hasTool();
}
