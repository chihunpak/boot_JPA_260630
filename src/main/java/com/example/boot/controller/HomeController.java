package com.example.boot.controller;

import com.example.boot.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final BoardRepository boardRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("bestBoards", boardRepository.findTop5ByOrderByReadCountDesc());
        return "index";
    }
}