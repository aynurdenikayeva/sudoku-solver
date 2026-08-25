package com.example.sudoku.controller;

import com.example.sudoku.service.SudokuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
        model.addAttribute("fixed", sudokuService.getFixed());
        model.addAttribute("completed", sudokuService.isCompleted());
        return "sudoku";
    }

    @PostMapping("/add")
    public String addNumber(
            @RequestParam int row,
            @RequestParam int col,
            @RequestParam(required = false) Integer number,
            RedirectAttributes redirectAttributes) {

        int numValue = (number == null) ? 0 : number;

        String message = sudokuService.addNumber(row, col, numValue);
        redirectAttributes.addFlashAttribute("message", message);
        return "redirect:/sudoku";
    }

    @PostMapping("/new")
    public String newGame() {
        sudokuService.newGame();
        return "redirect:/sudoku";
    }
}