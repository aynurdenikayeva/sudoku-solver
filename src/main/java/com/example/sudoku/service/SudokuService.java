package com.example.sudoku.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class SudokuService {

    private final int[][] board = new int[9][9];
    private final int[][] solution = new int[9][9];
    private final boolean[][] fixed = new boolean[9][9];
    private final Random random = new Random();

    public SudokuService() {
        generateSudoku();
    }

    public int[][] getBoard() {
        return board;
    }

    public boolean[][] getFixed() {
        return fixed;
    }

    public void generateSudoku() {
        clearBoard();
        generateCompleteBoard();
        copyBoardToSolution();
        removeNumbers();
    }

    private boolean generateCompleteBoard() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == 0) {
                    int[] numbers = getShuffledNumbers();
                    for (int number : numbers) {
                        if (isValid(row, col, number)) {
                            board[row][col] = number;
                            if (generateCompleteBoard()) {
                                return true;
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private int[] getShuffledNumbers() {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        for (int i = numbers.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;
        }
        return numbers;
    }

    private boolean isValid(int row, int col, int number) {
        for (int j = 0; j < 9; j++) {
            if (board[row][j] == number) return false;
        }
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == number) return false;
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == number) return false;
            }
        }
        return true;
    }

    private void copyBoardToSolution() {
        for (int i = 0; i < 9; i++) {
            System.arraycopy(board[i], 0, solution[i], 0, 9);
        }
    }

    private void removeNumbers() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                fixed[i][j] = true;
            }
        }

        int removed = 0;
        while (removed < 45) {
            int row = random.nextInt(9);
            int col = random.nextInt(9);
            if (board[row][col] != 0) {
                board[row][col] = 0;
                fixed[row][col] = false;
                removed++;
            }
        }
    }

    public String addNumber(int row, int col, int number) {
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            return "❌ Sətir və sütun 0-8 aralığında olmalıdır!";
        }

        if (number < 1 || number > 9) {
            return "❌ Rəqəm 1-9 aralığında olmalıdır!";
        }

        if (fixed[row][col]) {
            return "❌ Bu xana dəyişdirilə bilməz!";
        }

        if (solution[row][col] != number) {
            return "❌ Səhv rəqəm!";
        }

        board[row][col] = number;

        if (isCompleted()) {
            return "🎉 Təbriklər! Sudoku tamamlandı!";
        }

        return "✅ Düzgün rəqəm!";
    }

    public boolean isCompleted() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != solution[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public void newGame() {
        generateSudoku();
    }

    public void clearBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = 0;
                solution[i][j] = 0;
                fixed[i][j] = false;
            }
        }
    }
}