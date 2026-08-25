package com.example.sudoku.controller;

import com.example.sudoku.service.SudokuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sudoku")
public class SudokuController {
    private final SudokuService sudokuService;
    public SudokuController(SudokuService sudokuService) {
        this.sudokuService = sudokuService;
    }
    @GetMapping
    public String showBoard(Model model) {
        model.addAttribute("board", sudokuService.getBoard());
        return "sudoku";
    }
    @PostMapping("/add")
    public String addNumber(
            @RequestParam int row,
            @RequestParam int col,
            @RequestParam int number,
            Model model) {
        String message =
                sudokuService.addNumber(row, col, number);
        model.addAttribute("board", sudokuService.getBoard());
        model.addAttribute("message", message);
        return "sudoku";
    }
    @PostMapping("/clear")
    public String clearBoard() {
        sudokuService.clearBoard();
        return "redirect:/sudoku";
    }
}