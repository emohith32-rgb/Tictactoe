/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 */
public class UC6 {

    // Internal state: 3x3 board represented by a 2D char array
    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Places a sample move 
     * and prints the updated cell value.
     */
    public static void main(String[] args) {
        // Test move: Placing 'X' at the top-left corner (0, 0)
        placeMove(0, 0, 'X');
        
        // Output the result to verify the state update
        System.out.println("Value at [0][0]: " + board[0][0]);
    }

    /**
     * Updates the board by placing the given symbol at 
     * the specified row and column.
     * 
     * @param row    The horizontal index (0-2)
     * @param col    The vertical index (0-2)
     * @param symbol The character to place ('X' or 'O')
     */
    static void placeMove(int row, int col, char symbol) {
        // State Update: Assigning the symbol to the specific array coordinate
        board[row][col] = symbol;
    }
}