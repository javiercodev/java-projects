import java.util.Random;
import java.util.Arrays;

public class MineSweeper {

    private static final int ROWS = 8;
    private static final int COLS = 8;

    private static final int MINE = -1;
    private static final int VOID = 0;
    private static final int TOTAL_MINES = 10;

    public static void main(String[] args) {
        int[][] board = new int[ROWS][COLS];

        // Fills the board with randomly placed mines.
        fillMines(new Random(), board);
        System.out.println(Arrays.deepToString(board));
        System.out.println();

        // Counts the adjacent mines for each cell.
        countMines(board);
        System.out.println(Arrays.deepToString(board));

        // Prints the final board.
        printBoard(board);
    }

    // Places the specified number of mines randomly without repeating positions.
    private static void fillMines(Random r, int[][] board) {
        int placedMines = 0;
        while (placedMines < TOTAL_MINES) {
            int row = r.nextInt(ROWS);
            int col = r.nextInt(COLS);
            if (board[row][col] != MINE) {
                board[row][col] = MINE;
                placedMines++;
            }
        }
    }

    private static void countMines(int[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] != MINE) {
                    int adjacentMines = countAdjacentMines(board, row, col);
                    board[row][col] = adjacentMines;
                }                
            }
        }
    }
    
    private static int countAdjacentMines(int[][] board, int row, int col) {
        int mines = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) { continue; } // Skips the current cell.
                int newRow = row + i;
                int newCol = col + j;
                // Checks that the neighboring position is within the board boundaries.
                if ((newRow >= 0 && newRow < board.length) && (newCol >= 0 && newCol < board[newRow].length)) {
                    if (board[newRow][newCol] == MINE) { mines++; }
                }
            }
        }
        return mines;
    }

    private static void printBoard(int[][] board) {
        System.out.println("     ");
        // Prints the column indices.
        for (int j = 0; j < board[0].length; j++) {
            System.out.print("    " + (j + 1));
        }
        System.out.println();

        // Prints the row indices and cell values.
        for (int i = 0; i < board.length; i++) {
            System.out.print((i + 1) + "   ");
            for (int j = 0; j < board[i].length; j++) {
                switch (board[i][j]) {
                    case MINE -> System.out.print("*    ");
                    case VOID -> System.out.print(".    ");
                    default -> System.out.print(board[i][j] + "    ");
                }
            }
            System.out.println();
        }
    }
}