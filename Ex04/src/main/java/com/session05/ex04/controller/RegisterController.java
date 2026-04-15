package com.session05.ex04.controller;

import com.session05.ex04.model.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class RegisterController {
    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("registerDto", new RegisterDto());
        return "register-form";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("registerDto") RegisterDto dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "register-form";
        }

        return "success";
    }
}