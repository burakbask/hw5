package puzzle.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import puzzle.exceptions.UnmovableFixedBoxException;
import puzzle.interfaces.Rollable;

/*
 * ANSWER TO COLLECTIONS QUESTION:
 * 
 * I chose ArrayList<ArrayList<Box>> (a 2D ArrayList) to represent the 8x8 grid.
 * 
 * Reasoning:
 * 1. O(1) Random Access: ArrayList provides constant-time access via get(index),
 *    which is essential for frequently accessing specific grid coordinates like R3-C4.
 *    This is crucial for rolling operations, tool usage, and display functions.
 * 
 * 2. Collections Framework Requirement: ArrayList is part of the Java Collections
 *    Framework, satisfying the assignment's requirement to use Collections.
 * 
 * 3. Dynamic Replacement: Unlike arrays, ArrayList allows easy element replacement
 *    via set(index, element), which is useful for the BoxFixer tool that replaces
 *    boxes with FixedBox copies.
 * 
 * 4. Type Safety with Generics: Using ArrayList<Box> ensures compile-time type
 *    checking, preventing incorrect object types from being added to the grid.
 * 
 * 5. Iteration Support: ArrayList implements Iterable, allowing enhanced for-loops
 *    and stream operations for tasks like counting target letters.
 * 
 * Alternative Considered: LinkedList was considered but rejected because it has
 * O(n) access time for random access, which would slow down grid operations.
 * HashMap<String, Box> with "R1-C1" keys was also considered but would be
 * less efficient for row/column operations during rolling.
 */

/**
 * Represents the 8x8 grid of boxes in the puzzle game.
 * Manages box placement, rolling mechanics, and domino effects.
 */
public class BoxGrid {
    
    /** The 2D ArrayList holding all boxes */
    private ArrayList<ArrayList<Box>> grid;
    
    /** Grid dimensions */
    private static final int ROWS = 8;
    private static final int COLS = 8;
    
    /** Random generator for box generation */
    private Random random;
    
    /** Set to track which boxes were rolled in current turn */
    private Set<String> rolledBoxes;
    
    /**
     * Constructor - initializes the 8x8 grid with random boxes.
     */
    public BoxGrid() {
        grid = new ArrayList<>();
        random = new Random();
        rolledBoxes = new HashSet<>();
        initializeGrid();
    }
    
    /**
     * Initializes the grid with randomly generated boxes.
     * Box types: RegularBox (85%), UnchangingBox (10%), FixedBox (5%)
     */
    private void initializeGrid() {
        for (int i = 0; i < ROWS; i++) {
            ArrayList<Box> row = new ArrayList<>();
            for (int j = 0; j < COLS; j++) {
                row.add(generateRandomBox());
            }
            grid.add(row);
        }
    }
    
    /**
     * Generates a random box based on probability distribution.
     * @return A new Box instance (RegularBox, UnchangingBox, or FixedBox)
     */
    private Box generateRandomBox() {
        int chance = random.nextInt(100);
        
        if (chance < 5) {
            // 0-4: FixedBox (5%)
            return new FixedBox();
        } else if (chance < 15) {
            // 5-14: UnchangingBox (10%)
            return new UnchangingBox();
        } else {
            // 15-99: RegularBox (85%)
            return new RegularBox();
        }
    }
    
    /**
     * Gets the box at the specified position.
     * @param row Row index (0-7)
     * @param col Column index (0-7)
     * @return The Box at the position, or null if out of bounds
     */
    public Box getBox(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            return null;
        }
        return grid.get(row).get(col);
    }
    
    /**
     * Replaces the box at the specified position.
     * @param row Row index (0-7)
     * @param col Column index (0-7)
     * @param newBox The new box to place
     */
    public void replaceBox(int row, int col, Box newBox) {
        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            grid.get(row).set(col, newBox);
        }
    }
    
    /**
     * Clears the set of rolled boxes (called at the start of each turn).
     */
    public void clearRolledBoxes() {
        rolledBoxes.clear();
    }
    
    /**
     * Checks if a box was rolled in the current turn.
     * @param row Row index
     * @param col Column index
     * @return true if the box was rolled this turn
     */
    public boolean wasRolledThisTurn(int row, int col) {
        return rolledBoxes.contains(row + "-" + col);
    }
    
    /**
     * Checks if the given position is on the edge of the grid.
     * @param row Row index (0-7)
     * @param col Column index (0-7)
     * @return true if the position is on any edge
     */
    public boolean isEdgePosition(int row, int col) {
        return row == 0 || row == ROWS - 1 || col == 0 || col == COLS - 1;
    }
    
    /**
     * Checks if the given position is a corner of the grid.
     * @param row Row index (0-7)
     * @param col Column index (0-7)
     * @return true if the position is a corner
     */
    public boolean isCornerPosition(int row, int col) {
        return (row == 0 || row == ROWS - 1) && (col == 0 || col == COLS - 1);
    }
    
    /**
     * Gets the valid rolling direction for an edge box.
     * Returns -1 if not on edge, or the single valid direction.
     * For corners, returns -2 to indicate choice is needed.
     * @param row Row index
     * @param col Column index
     * @return Direction code or special value
     */
    public int getEdgeDirection(int row, int col) {
        if (isCornerPosition(row, col)) {
            return -2; // Corner - needs choice
        }
        
        if (row == 0) return Rollable.DOWN;      // Top edge - roll down
        if (row == ROWS - 1) return Rollable.UP; // Bottom edge - roll up
        if (col == 0) return Rollable.RIGHT;     // Left edge - roll right
        if (col == COLS - 1) return Rollable.LEFT; // Right edge - roll left
        
        return -1; // Not on edge
    }
    
    /**
     * Gets the two possible directions for a corner box.
     * @param row Row index
     * @param col Column index
     * @return Array of two valid directions, or null if not a corner
     */
    public int[] getCornerDirections(int row, int col) {
        if (!isCornerPosition(row, col)) {
            return null;
        }
        
        if (row == 0 && col == 0) {
            // Top-left corner: can roll right or down
            return new int[]{Rollable.RIGHT, Rollable.DOWN};
        } else if (row == 0 && col == COLS - 1) {
            // Top-right corner: can roll left or down
            return new int[]{Rollable.LEFT, Rollable.DOWN};
        } else if (row == ROWS - 1 && col == 0) {
            // Bottom-left corner: can roll right or up
            return new int[]{Rollable.RIGHT, Rollable.UP};
        } else {
            // Bottom-right corner: can roll left or up
            return new int[]{Rollable.LEFT, Rollable.UP};
        }
    }
    
    /**
     * Rolls all boxes in a row or column starting from the edge.
     * Implements the domino effect - rolling stops at FixedBoxes.
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param direction Rolling direction
     * @return true if at least one box was rolled, false otherwise
     * @throws UnmovableFixedBoxException if the starting box is a FixedBox
     */
    public boolean rollFromEdge(int startRow, int startCol, int direction) 
            throws UnmovableFixedBoxException {
        
        Box startBox = getBox(startRow, startCol);
        
        // If starting box is FixedBox, throw exception
        if (startBox instanceof FixedBox) {
            throw new UnmovableFixedBoxException();
        }
        
        boolean rolledAny = false;
        
        // Determine which boxes to roll based on direction
        if (direction == Rollable.LEFT || direction == Rollable.RIGHT) {
            // Roll along the row
            rolledAny = rollRow(startRow, startCol, direction);
        } else {
            // Roll along the column
            rolledAny = rollColumn(startRow, startCol, direction);
        }
        
        return rolledAny;
    }
    
    /**
     * Rolls all boxes in a row, stopping at FixedBoxes.
     * @param rowIndex The row to roll
     * @param startCol Starting column
     * @param direction LEFT or RIGHT
     * @return true if at least one box was rolled
     */
    private boolean rollRow(int rowIndex, int startCol, int direction) {
        boolean rolledAny = false;
        
        if (direction == Rollable.RIGHT) {
            // Rolling right: start from left edge, go right
            for (int col = 0; col < COLS; col++) {
                Box box = getBox(rowIndex, col);
                if (box instanceof FixedBox) {
                    break; // Stop at FixedBox
                }
                try {
                    box.roll(direction);
                    rolledBoxes.add(rowIndex + "-" + col);
                    rolledAny = true;
                } catch (UnmovableFixedBoxException e) {
                    break;
                }
            }
        } else {
            // Rolling left: start from right edge, go left
            for (int col = COLS - 1; col >= 0; col--) {
                Box box = getBox(rowIndex, col);
                if (box instanceof FixedBox) {
                    break; // Stop at FixedBox
                }
                try {
                    box.roll(direction);
                    rolledBoxes.add(rowIndex + "-" + col);
                    rolledAny = true;
                } catch (UnmovableFixedBoxException e) {
                    break;
                }
            }
        }
        
        return rolledAny;
    }
    
    /**
     * Rolls all boxes in a column, stopping at FixedBoxes.
     * @param colIndex The column to roll
     * @param startRow Starting row
     * @param direction UP or DOWN
     * @return true if at least one box was rolled
     */
    private boolean rollColumn(int startRow, int colIndex, int direction) {
        boolean rolledAny = false;
        
        if (direction == Rollable.DOWN) {
            // Rolling down: start from top edge, go down
            for (int row = 0; row < ROWS; row++) {
                Box box = getBox(row, colIndex);
                if (box instanceof FixedBox) {
                    break; // Stop at FixedBox
                }
                try {
                    box.roll(direction);
                    rolledBoxes.add(row + "-" + colIndex);
                    rolledAny = true;
                } catch (UnmovableFixedBoxException e) {
                    break;
                }
            }
        } else {
            // Rolling up: start from bottom edge, go up
            for (int row = ROWS - 1; row >= 0; row--) {
                Box box = getBox(row, colIndex);
                if (box instanceof FixedBox) {
                    break; // Stop at FixedBox
                }
                try {
                    box.roll(direction);
                    rolledBoxes.add(row + "-" + colIndex);
                    rolledAny = true;
                } catch (UnmovableFixedBoxException e) {
                    break;
                }
            }
        }
        
        return rolledAny;
    }
    
    /**
     * Counts the number of boxes with the target letter on top.
     * @param targetLetter The letter to count
     * @return The count of matching boxes
     */
    public int countTargetLetters(char targetLetter) {
        int count = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (getBox(i, j).getTopSurface() == targetLetter) {
                    count++;
                }
            }
        }
        return count;
    }
    
    /**
     * Checks if any moves are possible (any non-fixed edge boxes).
     * @return true if at least one edge box can be rolled
     */
    public boolean hasValidMoves() {
        // Check all edge positions
        for (int col = 0; col < COLS; col++) {
            // Top row
            if (!(getBox(0, col) instanceof FixedBox)) return true;
            // Bottom row
            if (!(getBox(ROWS - 1, col) instanceof FixedBox)) return true;
        }
        for (int row = 1; row < ROWS - 1; row++) {
            // Left column
            if (!(getBox(row, 0) instanceof FixedBox)) return true;
            // Right column
            if (!(getBox(row, COLS - 1) instanceof FixedBox)) return true;
        }
        return false;
    }
    
    /**
     * Prints the grid in the format specified by the assignment.
     * Format: | R-E-M | where R=type, E=letter, M=mystery/O=opened
     */
    public void printGrid() {
        // Print column headers
        System.out.println("        C1      C2      C3      C4      C5      C6      C7      C8");
        System.out.println("    -----------------------------------------------------------------");
        
        for (int i = 0; i < ROWS; i++) {
            System.out.print("R" + (i + 1) + "  ");
            for (int j = 0; j < COLS; j++) {
                Box box = getBox(i, j);
                String type = box.getTypeString();
                char letter = box.getTopSurface();
                String marker = box.getContentMarker();
                System.out.print("| " + type + "-" + letter + "-" + marker + " ");
            }
            System.out.println("|");
            System.out.println("    -----------------------------------------------------------------");
        }
    }
    
    /**
     * Gets the number of rows in the grid.
     * @return Number of rows (8)
     */
    public int getRows() {
        return ROWS;
    }
    
    /**
     * Gets the number of columns in the grid.
     * @return Number of columns (8)
     */
    public int getCols() {
        return COLS;
    }
}
