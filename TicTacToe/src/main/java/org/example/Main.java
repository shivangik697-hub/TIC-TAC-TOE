package org.example;

public class Main {

    static char[][] board = new char[3][3];

    // Initialize board with empty spaces
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // UC6: Place Move on Board
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Display board
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        initializeBoard();

        // Sample moves
        placeMove(0, 0, 'X');
        placeMove(1, 1, 'O');
        placeMove(2, 2, 'X');

        // Print updated board
        printBoard();
    }
}