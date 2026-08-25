package com.example.sudoku.service;

import org.springframework.stereotype.Service;

@Service
public class SudokuService {
    private final int[][] board = new int[9][9];
    public int[][] getBoard() {
        return board;
    }
    public String addNumber(int row, int col, int number) {
        if (row < 0 || row > 8 ||
                col < 0 || col > 8 ||
                number < 1 || number > 9) {
            return "Xəta: Sətir/sütun 0-8, rəqəm isə 1-9 aralığında olmalıdır!";
        }
        for (int j = 0; j < 9; j++) {//sətr
            if (board[row][j] == number) {
                return "Xəta: Bu sətirdə artıq '" +
                        number + "' rəqəmi var!";
            }
        }
        for (int i = 0; i < 9; i++) {//sütun
            if (board[i][col] == number) {
                return "Xəta: Bu sütunda artıq '" +
                        number + "' rəqəmi var!";
            }
        }
        board[row][col] = number;
        return "Rəqəm uğurla yerləşdirildi!";
    }

    public void clearBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = 0;
            }
        }
    }
}