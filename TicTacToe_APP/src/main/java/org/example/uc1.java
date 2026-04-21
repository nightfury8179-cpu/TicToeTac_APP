package org.example;

public class uc1 public class TicTacToe_uc1 {
    static char[][] board = new char[3][3];
    public static void main(String[] args){
        initializationBoard();
        printBoard();
    }
    static void initializationBoard(){ 1 usage
        for(int row = 0;row<3;row++){
            for(int col = 0;col<3;col++) {
                board[row][col] = '-';
            } } }

    static void printboard(){ 1 usage
        for(int row = 0;row<3;row++) {
            for (int col = 0; col < 3; col++) {
                system.out.print(board[row][col]);
            }
            system.out.printn();
        } } }
