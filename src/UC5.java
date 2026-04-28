/**
 * TicTacToe
 * UC5 validates whether a move is inside the board boundaries (0-2)
 * and whether the selected cell is currently empty.
 */
public class UC5{

    // Initialized board for testing purposes
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    /**
     * Entry point of the program. Tests the validation logic
     * using sample row and column values.
     */
    public static void main(String[] args) {
        // Test Case 1: Valid move
        System.out.println("Is move [1][1] valid? " + isValidMove(1, 1));

        // Test Case 2: Out of bounds
        System.out.println("Is move [3][0] valid? " + isValidMove(3, 0));
        
        // Simulating a taken cell
        board[0][0] = 'X';
        // Test Case 3: Cell already occupied
        System.out.println("Is move [0][0] valid? " + isValidMove(0, 0));
    }

    /**
     * Checks if the given row and column are within bounds
     * and if the target cell is empty.
     * * @param row The row index (0-2)
     * @param col The column index (0-2)
     * @return true if valid, false otherwise.
     */
    static boolean isValidMove(int row, int col) {
        // 1. Boundary Checking: Ensure indices are between 0 and 2
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            System.out.println("Error: Move is out of board boundaries.");
            return false;
        }

        // 2. Occupancy Check: Ensure the cell contains the placeholder '-'
        if (board[row][col] != '-') {
            System.out.println("Error: This cell is already occupied.");
            return false;
        }

        // If both checks pass, the move is valid
        return true;
    }
}