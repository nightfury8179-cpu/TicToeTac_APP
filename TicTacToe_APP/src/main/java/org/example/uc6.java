package org.example;

public class uc6 public class Board {
    private char[][] board;

    public Board(int size) {
        board = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = '-';
            }
        }
    }
    public boolean placeMove(int row, int col, char symbol) {
        if (row < 0 || row >= board.length || col < 0 || col >= board.length) {
            System.out.println("Invalid position!");
            return false;
        }

        // Check if cell is already occupied
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }
        board[row][col] = symbol;
        return true;
    }
    public void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}{
}
