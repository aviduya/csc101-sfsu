import java.util.Scanner;

public class TicTacToe {

    static Scanner input = new Scanner(System.in);

    /**
     * Resets the game board to a default state
     *
     * @param board the gameboard in 2D array char.
     */
    public static void resetBoard(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
    }

    /**
     * Shows the passed gameboard
     *
     * @param board the gameboard in 2D array char.
     */
    public static void displayBoard(char[][] board) {
        System.out.println("+---+---+---+");
        for (int row = 0; row < board.length; row++) {
            System.out.print('|');
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(" " + board[row][col] + " " + "|");
            }
            System.out.println();
            System.out.println("+---+---+---+");
        }
    }

    /**
     * Check to see if the row and col allocation is valid.
     *
     * @param board  the gameboard in 2D array char.
     * @param row    intended row move coordinate for player.
     * @param col    intended col move coordinate for player.
     * @param player symbol that will fill coordinate.
     * @return if move is valid.
     */
    public static boolean insertMove(
        char[][] board,
        int row,
        int col,
        char player
    ) {
        // Check if attempted move is within bounds of board.
        if (row > 2 || row < 0 || col > 2 || col < 0) {
            return false;
        }

        // Check if board coordinate is occupied.
        if (board[row][col] != ' ') {
            return false;
        }

        // Assign board coordinate to player.
        board[row][col] = player;
        return true;
    }

    /**
     * Checks to see if the current state of the board has a winning allocations by the scoped player
     *
     * @param board the gameboard in 2D array char.
     * @return if the passed board is the winner.
     */
    public static boolean checkWinner(char[][] board) {
        // Winning condition coordinates
        char a;
        char b;
        char c;

        // Iterate over the board size.
        for (int i = 0; i < board.length; i++) {
            // Assign 3 row winning coordinates on player move for checking.
            a = board[i][0];
            b = board[i][1];
            c = board[i][2];

            // If all coordinates match in the row, and it's all coordinates occupied, scoped player wins.
            if (a != ' ' && a == b && b == c) {
                return true;
            }

            // Assign 3 col winning coordinates on player move for checking.
            a = board[0][i];
            b = board[1][i];
            c = board[2][i];

            if (a != ' ' && a == b && b == c) {
                return true;
            }
        }

        // Assign 3 left to right diagonal winning coordinates.
        a = board[0][0];
        b = board[1][1];
        c = board[2][2];

        if (a != ' ' && a == b && b == c) {
            return true;
        }

        // Assign 3 right to left diagonal winning coordinates.
        a = board[0][2];
        c = board[2][0];

        if (a != ' ' && a == b && b == c) {
            return true;
        }

        return false;
    }

    /**
     * Game loop that plays throughout a series.
     *
     * @param board the gameboard in 2D array char.
     * @param firstPlayer the starting player for the series
     * @return result of the game with the winner symbol or tie
     */
    public static char playGame(char[][] board, char firstPlayer) {
        char currentPlayer = firstPlayer;
        int moveCount = 0;

        // Main game loop
        while (true) {
            displayBoard(board);

            System.out.print(
                "Player " + currentPlayer + " enter move (row col): "
            );
            int row = input.nextInt();
            int col = input.nextInt();

            // Assigns the symbol to the specified coordinate; if assignment invalid, repeats question and re-assigns.
            while (!insertMove(board, row, col, currentPlayer)) {
                System.out.print(
                    "Invalid move. Player " +
                        currentPlayer +
                        " enter move (row col): "
                );
                row = input.nextInt();
                col = input.nextInt();
            }

            // Increment move amount
            moveCount++;

            // Check if winning or tie conditions are met; returns the winner symbol.
            if (checkWinner(board)) {
                displayBoard(board);
                System.out.println("Player " + currentPlayer + " wins!");
                return currentPlayer;
            } else if (moveCount == 9) {
                displayBoard(board);
                System.out.println("It's a Tie!");
                return 'T';
            } else {
                // if no winning or tie condition met, switch player
                currentPlayer = switch (currentPlayer) {
                    case 'X' -> 'O';
                    case 'O' -> 'X';
                    default -> currentPlayer;
                };
            }
        }
    }

    public static void main(String[] args) {
        int xWinCount = 0;
        int oWinCount = 0;
        int gameCount = 1;

        // Starting symbol
        char firstPlayer = 'O';

        // Starting board
        char[][] board = {
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' },
        };

        // Plays a series until 2 wins is achieved by either symbol
        while (xWinCount < 2 && oWinCount < 2) {
            System.out.println("===== Game " + gameCount + " =====");
            // Make sure game board is clean before starting a new game
            resetBoard(board);

            // Game loop; stored result of game (Win or Tie) from scoped player.
            char result = playGame(board, firstPlayer);
            switch (result) {
                case 'X':
                    xWinCount++;
                    break;
                case 'O':
                    oWinCount++;
                    break;
                case 'T':
                    System.out.println("Ties don't count.");
                    break;
            }

            // Game n completed and counter incremented.
            System.out.println(
                "Score: " + "X: " + xWinCount + " - " + "O: " + oWinCount
            );

            gameCount++;

            // Switch starting player for the next game
            firstPlayer = switch (firstPlayer) {
                case 'X' -> 'O';
                case 'O' -> 'X';
                default -> firstPlayer;
            };
        }

        // Series winner
        if (xWinCount == 2) {
            System.out.println("Player X wins the series!");
        } else {
            System.out.println("Player O wins the series!");
        }
    }
}
