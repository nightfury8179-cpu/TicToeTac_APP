import java.util.Random;

public boolean computerMove(char[][] board, char symbol) {

    Random rand = new Random();
    int row, col;

    // Loop until a valid move is found
    while (true) {

        // Generate random slot 1–9
        int slot = rand.nextInt(9) + 1;

        // Convert 1–9 into 2D indices
        row = (slot - 1) / 3;
        col = (slot - 1) % 3;

        // Check if the cell is empty
        if (board[row][col] == '-') {
            board[row][col] = symbol; // STATE UPDATE
            System.out.println("Computer placed at: " + slot);
            return true;
        }

        // If not valid, loop continues (Loop Until Valid)
    }
}
