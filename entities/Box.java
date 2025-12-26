package puzzle.entities;

import java.util.Random;
import puzzle.interfaces.Rollable;
import puzzle.interfaces.Stampable;
import puzzle.interfaces.Openable;
import puzzle.tools.SpecialTool;
import puzzle.exceptions.UnmovableFixedBoxException;
import puzzle.exceptions.EmptyBoxException;

/**
 * Abstract base class representing a cubic box with 6 surfaces.
 * Each surface has a letter stamped on it (A-H).
 * A box cannot have the same letter more than twice on its surfaces.
 * 
 * Surface indices:
 * 0: Top, 1: Bottom, 2: Front, 3: Back, 4: Left, 5: Right
 */
public abstract class Box implements Rollable, Stampable, Openable {
    
    /** The 6 surfaces of the box with stamped letters */
    protected char[] surfaces;
    
    /** The tool contained inside the box (may be null) */
    protected SpecialTool containedTool;
    
    /** Whether the box has been opened */
    protected boolean opened;
    
    /** Random generator for various operations */
    protected static Random random = new Random();
    
    /**
     * Default constructor - generates random letters for surfaces.
     */
    public Box() {
        surfaces = new char[6];
        opened = false;
        generateRandomLetters();
    }
    
    /**
     * Constructor with predefined surfaces (used for copying).
     * @param surfacesCopy The surface letters to copy
     */
    public Box(char[] surfacesCopy) {
        surfaces = new char[6];
        System.arraycopy(surfacesCopy, 0, this.surfaces, 0, 6);
        opened = false;
    }
    
    /**
     * Generates random letters (A-H) for all 6 surfaces.
     * Ensures no letter appears more than twice.
     */
    protected void generateRandomLetters() {
        int[] letterCounts = new int[8]; // Counts for A-H
        
        for (int i = 0; i < 6; i++) {
            boolean placed = false;
            while (!placed) {
                int letterIndex = random.nextInt(8); // 0-7 corresponds to A-H
                if (letterCounts[letterIndex] < 2) {
                    surfaces[i] = (char) ('A' + letterIndex);
                    letterCounts[letterIndex]++;
                    placed = true;
                }
            }
        }
    }
    
    // ==================== Rollable Interface Implementation ====================
    
    /**
     * Rolls the box in the specified direction, changing which surface is on top.
     * @param direction 0:Up, 1:Down, 2:Left, 3:Right
     * @throws UnmovableFixedBoxException if the box cannot be rolled
     */
    @Override
    public void roll(int direction) throws UnmovableFixedBoxException {
        char temp = surfaces[0]; // Top
        
        switch (direction) {
            case UP: // Roll upward: Top->Back, Back->Bottom, Bottom->Front, Front->Top
                surfaces[0] = surfaces[2]; // Top = Front
                surfaces[2] = surfaces[1]; // Front = Bottom
                surfaces[1] = surfaces[3]; // Bottom = Back
                surfaces[3] = temp;        // Back = Old Top
                break;
                
            case DOWN: // Roll downward: Top->Front, Front->Bottom, Bottom->Back, Back->Top
                surfaces[0] = surfaces[3]; // Top = Back
                surfaces[3] = surfaces[1]; // Back = Bottom
                surfaces[1] = surfaces[2]; // Bottom = Front
                surfaces[2] = temp;        // Front = Old Top
                break;
                
            case LEFT: // Roll left: Top->Right, Right->Bottom, Bottom->Left, Left->Top
                surfaces[0] = surfaces[5]; // Top = Right
                surfaces[5] = surfaces[1]; // Right = Bottom
                surfaces[1] = surfaces[4]; // Bottom = Left
                surfaces[4] = temp;        // Left = Old Top
                break;
                
            case RIGHT: // Roll right: Top->Left, Left->Bottom, Bottom->Right, Right->Top
                surfaces[0] = surfaces[4]; // Top = Left
                surfaces[4] = surfaces[1]; // Left = Bottom
                surfaces[1] = surfaces[5]; // Bottom = Right
                surfaces[5] = temp;        // Right = Old Top
                break;
        }
    }
    
    @Override
    public boolean canRoll() {
        return true; // Default: boxes can roll (FixedBox overrides this)
    }
    
    // ==================== Stampable Interface Implementation ====================
    
    /**
     * Stamps a new letter on the top surface.
     * @param letter The letter to stamp
     * @return true if successful
     */
    @Override
    public boolean stamp(char letter) {
        if (canBeStamped()) {
            surfaces[0] = letter;
            return true;
        }
        return false;
    }
    
    @Override
    public boolean canBeStamped() {
        return true; // Default: boxes can be stamped (UnchangingBox overrides this)
    }
    
    // ==================== Openable Interface Implementation ====================
    
    @Override
    public SpecialTool open() throws EmptyBoxException {
        if (opened) {
            throw new EmptyBoxException("This box has already been opened!");
        }
        opened = true;
        if (containedTool == null) {
            throw new EmptyBoxException();
        }
        return containedTool;
    }
    
    @Override
    public boolean isOpened() {
        return opened;
    }
    
    @Override
    public boolean hasTool() {
        return containedTool != null;
    }
    
    // ==================== Additional Methods ====================
    
    /**
     * Flips the box upside down (swaps top and bottom).
     */
    public void flip() {
        char temp = surfaces[0];
        surfaces[0] = surfaces[1];
        surfaces[1] = temp;
    }
    
    /**
     * Gets the letter on the top surface.
     * @return The top surface letter
     */
    public char getTopSurface() {
        return surfaces[0];
    }
    
    /**
     * Gets the letter on the bottom surface.
     * @return The bottom surface letter
     */
    public char getBottomSurface() {
        return surfaces[1];
    }
    
    /**
     * Gets all surface letters.
     * @return Copy of the surfaces array
     */
    public char[] getSurfaces() {
        char[] copy = new char[6];
        System.arraycopy(surfaces, 0, copy, 0, 6);
        return copy;
    }
    
    /**
     * Sets the top surface letter directly.
     * @param letter The letter to set
     */
    public void setTopSurface(char letter) {
        surfaces[0] = letter;
    }
    
    /**
     * Gets the type string for grid display (R, X, U).
     * @return Single character representing box type
     */
    public abstract String getTypeString();
    
    /**
     * Gets the content marker (M for Mystery/unopened, O for Opened/Empty).
     * M = Mystery (box not opened yet, may or may not contain tool)
     * O = Opened (box has been opened) or FixedBox (always empty)
     * @return Content marker string
     */
    public String getContentMarker() {
        if (opened) {
            return "O"; // Box has been opened
        }
        return "M"; // Mystery - not opened yet
    }
    
    /**
     * Generates the cube diagram for viewing all surfaces.
     * Format matches the specification in the assignment.
     * @return String representation of the cube diagram
     */
    public String getCubeDiagram() {
        StringBuilder sb = new StringBuilder();
        // Surface indices: 0:Top, 1:Bottom, 2:Front, 3:Back, 4:Left, 5:Right
        
        sb.append("      -----\n");
        sb.append("      | ").append(surfaces[3]).append(" |\n");  // Back
        sb.append("-------------\n");
        sb.append("| ").append(surfaces[4]).append(" | ").append(surfaces[0]).append(" | ").append(surfaces[5]).append(" |\n"); // Left, Top, Right
        sb.append("-------------\n");
        sb.append("      | ").append(surfaces[2]).append(" |\n");  // Front
        sb.append("      -----\n");
        sb.append("      | ").append(surfaces[1]).append(" |\n");  // Bottom
        sb.append("      -----");
        
        return sb.toString();
    }
    
    /**
     * Marks the box as opened and removes its tool.
     */
    public void markAsOpened() {
        this.opened = true;
        this.containedTool = null;
    }
    
    /**
     * Sets the contained tool (used during initialization).
     * @param tool The tool to place inside the box
     */
    protected void setContainedTool(SpecialTool tool) {
        this.containedTool = tool;
    }
}
