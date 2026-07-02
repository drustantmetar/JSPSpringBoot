package com.example.demo.controller;

import com.example.demo.entity.entity;
import com.example.demo.service.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class UserController {

    @Autowired
    private Users usersService;

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("ember", new entity());
        return "form";
    }

    @PostMapping("/saveTransaction")
    public String saveTransaction(@ModelAttribute entity ember, Model model) {
        usersService.saveTransaction(ember);
        model.addAttribute("transaction", ember);
        return "result";
    }
}
