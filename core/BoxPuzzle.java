package puzzle.core;

import java.util.Scanner;

import puzzle.entities.Box;
import puzzle.entities.BoxGrid;
import puzzle.entities.FixedBox;
import puzzle.exceptions.EmptyBoxException;
import puzzle.exceptions.UnmovableFixedBoxException;
import puzzle.interfaces.Rollable;
import puzzle.tools.*;

/**
 * Main game controller for the Box Top Side Matching Puzzle App.
 * Manages game flow, turns, and player interactions.
 * Contains an inner class MenuHandler for menu operations.
 */
public class BoxPuzzle {
    
    /** The game grid containing all boxes */
    private BoxGrid boxGrid;
    
    /** The target letter players try to maximize */
    private char targetLetter;
    
    /** Maximum number of turns in the game */
    private static final int MAX_TURNS = 5;
    
    /** Scanner for user input */
    private Scanner scanner;
    
    /** Inner class instance for handling menu operations */
    private MenuHandler menuHandler;
    
    /**
     * Constructor - initializes the game components.
     */
    public BoxPuzzle() {
        this.boxGrid = new BoxGrid();
        this.scanner = new Scanner(System.in);
        this.targetLetter = generateTargetLetter();
        this.menuHandler = new MenuHandler();
    }
    
    /**
     * Generates a random target letter from A to H.
     * @return Random character from 'A' to 'H'
     */
    private char generateTargetLetter() {
        return (char) ('A' + (int)(Math.random() * 8));
    }
    
    /**
     * Main game loop - runs the game for 5 turns.
     */
    public void play() {
        // Welcome message
        System.out.println("Welcome to Box Top Side Matching Puzzle App. An 8x8 box grid is being generated.");
        System.out.println("Your goal is to maximize the letter \"" + targetLetter + "\" on the top sides of the boxes.");
        System.out.println("\nThe initial state of the box grid:");
        boxGrid.printGrid();
        
        // Main game loop
        for (int turn = 1; turn <= MAX_TURNS; turn++) {
            System.out.println("\n=====> TURN " + turn + ":");
            
            // Check if any moves are possible
            if (!boxGrid.hasValidMoves()) {
                System.out.println("No valid moves available. All edge boxes are fixed.");
                System.out.println("\n******** GAME OVER ********");
                System.out.println("The game ended early with a FAILURE message.");
                endGame();
                return;
            }
            
            // Clear rolled boxes tracking for new turn
            boxGrid.clearRolledBoxes();
            
            // Phase 0: Optional box viewing
            menuHandler.handleBoxViewing();
            
            // Phase 1: Edge box selection and rolling
            boolean turnWasted = menuHandler.handleRollingPhase(turn);
            
            if (turnWasted) {
                // Turn was wasted due to FixedBox selection
                System.out.println("Continuing to the next turn...");
                continue;
            }
            
            // Phase 2: Box opening and tool usage
            menuHandler.handleOpeningPhase(turn);
            
            // End of turn
            System.out.println("\nEnd of Turn " + turn);
        }
        
        // Game over
        endGame();
    }
    
    /**
     * Ends the game and displays final results.
     */
    private void endGame() {
        System.out.println("\n******** GAME OVER ********");
        System.out.println("The final state of the box grid:");
        boxGrid.printGrid();
        
        int count = boxGrid.countTargetLetters(targetLetter);
        System.out.println("\nTHE TOTAL NUMBER OF TARGET LETTER \"" + targetLetter + "\" IN THE BOX GRID --> " + count);
        
        if (count > 0) {
            System.out.println("The game has been SUCCESSFULLY completed!");
        } else {
            System.out.println("FAILURE: No target letters found on top sides.");
        }
    }
    
    // ==================== INNER CLASS: MenuHandler ====================
    
    /**
     * Inner class responsible for handling all menu operations.
     * Manages user input, validation, and game phase execution.
     */
    private class MenuHandler {
        
        /**
         * Handles the optional box viewing at the start of each turn.
         * Player can view all 6 surfaces of any box.
         */
        public void handleBoxViewing() {
            System.out.print("---> Do you want to view all surfaces of a box? [1] Yes or [2] No? ");
            
            String choice = getValidatedInput("[12]", "Please enter 1 or 2: ");
            
            if (choice.equals("1")) {
                System.out.print("Please enter the location of the box you want to view: ");
                int[] coords = getValidatedLocation();
                
                if (coords != null) {
                    Box box = boxGrid.getBox(coords[0], coords[1]);
                    System.out.println(box.getCubeDiagram());
                }
            } else {
                System.out.println("Continuing to the first stage...");
            }
        }
        
        /**
         * Handles the first stage of a turn: edge box selection and rolling.
         * @param turn Current turn number
         * @return true if turn was wasted (FixedBox selected), false otherwise
         */
        public boolean handleRollingPhase(int turn) {
            System.out.println("---> TURN " + turn + " – FIRST STAGE:");
            
            while (true) {
                System.out.print("Please enter the location of the edge box you want to roll: ");
                int[] coords = getValidatedLocation();
                
                if (coords == null) {
                    continue;
                }
                
                int row = coords[0];
                int col = coords[1];
                
                // Check if on edge
                if (!boxGrid.isEdgePosition(row, col)) {
                    System.out.print("INCORRECT INPUT: The chosen box is not on any of the edges. Please reenter the location: ");
                    continue;
                }
                
                // Check if FixedBox
                Box selectedBox = boxGrid.getBox(row, col);
                if (selectedBox instanceof FixedBox) {
                    System.out.println("HOWEVER, IT IS FIXED BOX AND CANNOT BE MOVED.");
                    return true; // Turn wasted
                }
                
                // Determine direction
                int direction;
                if (boxGrid.isCornerPosition(row, col)) {
                    // Corner: offer choice
                    direction = getCornerDirection(row, col);
                } else {
                    // Non-corner edge: automatic direction
                    direction = boxGrid.getEdgeDirection(row, col);
                    String dirName = getDirectionName(direction);
                    System.out.println("The chosen box is automatically rolled to " + dirName + ".");
                }
                
                // Perform rolling
                try {
                    boolean rolledAny = boxGrid.rollFromEdge(row, col, direction);
                    
                    if (rolledAny) {
                        // Check if stopped by FixedBox
                        String dirName = getDirectionName(direction);
                        if (hasFixedBoxInPath(row, col, direction)) {
                            System.out.println("The chosen box and any box on its path have been rolled to the " + 
                                             dirName + " until a FixedBox has been reached.");
                        } else {
                            System.out.println("The chosen box and any box on its path have been rolled to the " + dirName + ".");
                        }
                        System.out.println("The new state of the box grid:");
                        boxGrid.printGrid();
                        return false; // Turn continues
                    }
                } catch (UnmovableFixedBoxException e) {
                    System.out.println("EXCEPTION: " + e.getMessage());
                    return true; // Turn wasted
                }
            }
        }
        
        /**
         * Handles the second stage of a turn: opening a box and using its tool.
         * @param turn Current turn number
         */
        public void handleOpeningPhase(int turn) {
            System.out.println("---> TURN " + turn + " – SECOND STAGE:");
            
            while (true) {
                System.out.print("Please enter the location of the box you want to open: ");
                int[] coords = getValidatedLocation();
                
                if (coords == null) {
                    continue;
                }
                
                int row = coords[0];
                int col = coords[1];
                
                // Check if box was rolled this turn
                if (!boxGrid.wasRolledThisTurn(row, col)) {
                    System.out.print("INCORRECT INPUT: The chosen box was not rolled during the first stage. Please reenter the location: ");
                    continue;
                }
                
                Box box = boxGrid.getBox(row, col);
                
                // Check if already opened
                if (box.isOpened()) {
                    System.out.print("INCORRECT INPUT: This box has already been opened. Please reenter the location: ");
                    continue;
                }
                
                // Try to open the box
                try {
                    SpecialTool tool = box.open();
                    System.out.println("The box on location R" + (row + 1) + "-C" + (col + 1) + 
                                     " is opened. It contains a SpecialTool --> " + tool.getToolName());
                    
                    // Use the tool with generics
                    useTool(tool);
                    
                    // Display updated grid
                    System.out.println("The new state of the box grid:");
                    boxGrid.printGrid();
                    return;
                    
                } catch (EmptyBoxException e) {
                    System.out.println("BOX IS EMPTY! Continuing to the next turn...");
                    return;
                }
            }
        }
        
        /**
         * Generic method to use a SpecialTool.
         * Demonstrates use of generics as required by the assignment.
         * @param <T> Type extending SpecialTool
         * @param tool The tool to use
         */
        public <T extends SpecialTool> void useTool(T tool) {
            System.out.print("Please enter the location of the box to use this SpecialTool: ");
            
            if (tool instanceof MassRowStamp) {
                System.out.print("Select Row (1-8): ");
                int row = getValidatedNumber(1, 8) - 1;
                tool.use(boxGrid, targetLetter, row);
                
            } else if (tool instanceof MassColumnStamp) {
                System.out.print("Select Column (1-8): ");
                int col = getValidatedNumber(1, 8) - 1;
                tool.use(boxGrid, targetLetter, col);
                
            } else if (tool instanceof PlusShapeStamp) {
                int[] coords = getValidatedLocation();
                if (coords != null) {
                    tool.use(boxGrid, targetLetter, coords[0], coords[1]);
                }
                
            } else if (tool instanceof BoxFlipper) {
                int[] coords = getValidatedLocation();
                if (coords != null) {
                    tool.use(boxGrid, targetLetter, coords[0], coords[1]);
                }
                
            } else if (tool instanceof BoxFixer) {
                int[] coords = getValidatedLocation();
                if (coords != null) {
                    tool.use(boxGrid, targetLetter, coords[0], coords[1]);
                }
            }
        }
        
        /**
         * Gets corner direction choice from user.
         * @param row Row index
         * @param col Column index
         * @return Selected direction
         */
        private int getCornerDirection(int row, int col) {
            int[] directions = boxGrid.getCornerDirections(row, col);
            String dir1Name = getDirectionName(directions[0]);
            String dir2Name = getDirectionName(directions[1]);
            
            System.out.print("The chosen box can be rolled to either [1] " + dir1Name + 
                           " or [2] " + dir2Name + ": ");
            
            String choice = getValidatedInput("[12]", "Please enter 1 or 2: ");
            
            return choice.equals("1") ? directions[0] : directions[1];
        }
        
        /**
         * Gets direction name from direction constant.
         * @param direction Direction constant
         * @return Direction name string
         */
        private String getDirectionName(int direction) {
            switch (direction) {
                case Rollable.UP: return "upwards";
                case Rollable.DOWN: return "downwards";
                case Rollable.LEFT: return "left";
                case Rollable.RIGHT: return "right";
                default: return "unknown";
            }
        }
        
        /**
         * Checks if there's a FixedBox in the rolling path.
         * @param startRow Starting row
         * @param startCol Starting column
         * @param direction Rolling direction
         * @return true if FixedBox blocks the path
         */
        private boolean hasFixedBoxInPath(int startRow, int startCol, int direction) {
            if (direction == Rollable.LEFT || direction == Rollable.RIGHT) {
                for (int col = 0; col < boxGrid.getCols(); col++) {
                    if (boxGrid.getBox(startRow, col) instanceof FixedBox) {
                        return true;
                    }
                }
            } else {
                for (int row = 0; row < boxGrid.getRows(); row++) {
                    if (boxGrid.getBox(row, startCol) instanceof FixedBox) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        /**
         * Gets and validates location input from user.
         * Accepts formats: "R1-C1", "r1-c1", "1-1"
         * @return int array {row, col} or null if invalid
         */
        private int[] getValidatedLocation() {
            while (true) {
                String input = scanner.next().trim().toUpperCase();
                
                try {
                    int row, col;
                    
                    if (input.startsWith("R") && input.contains("-C")) {
                        // Format: R1-C1
                        String[] parts = input.split("-");
                        row = Integer.parseInt(parts[0].substring(1)) - 1;
                        col = Integer.parseInt(parts[1].substring(1)) - 1;
                    } else if (input.contains("-")) {
                        // Format: 1-1
                        String[] parts = input.split("-");
                        row = Integer.parseInt(parts[0]) - 1;
                        col = Integer.parseInt(parts[1]) - 1;
                    } else {
                        System.out.print("INCORRECT INPUT: Invalid format. Use R1-C1 or 1-1: ");
                        continue;
                    }
                    
                    // Validate range
                    if (row < 0 || row >= 8 || col < 0 || col >= 8) {
                        System.out.print("INCORRECT INPUT: Position out of bounds. Please reenter: ");
                        continue;
                    }
                    
                    return new int[]{row, col};
                    
                } catch (Exception e) {
                    System.out.print("INCORRECT INPUT: Invalid format. Use R1-C1 or 1-1: ");
                }
            }
        }
        
        /**
         * Gets and validates input matching a regex pattern.
         * @param pattern Regex pattern to match
         * @param errorMessage Message to show on invalid input
         * @return Valid input string
         */
        private String getValidatedInput(String pattern, String errorMessage) {
            while (true) {
                String input = scanner.next().trim();
                if (input.matches(pattern)) {
                    return input;
                }
                System.out.print(errorMessage);
            }
        }
        
        /**
         * Gets and validates a number within a range.
         * @param min Minimum value (inclusive)
         * @param max Maximum value (inclusive)
         * @return Valid number
         */
        private int getValidatedNumber(int min, int max) {
            while (true) {
                try {
                    int num = Integer.parseInt(scanner.next().trim());
                    if (num >= min && num <= max) {
                        return num;
                    }
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                } catch (NumberFormatException e) {
                    System.out.print("Invalid number. Please try again: ");
                }
            }
        }
    }
}
