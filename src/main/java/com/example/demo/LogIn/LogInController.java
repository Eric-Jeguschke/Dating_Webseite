package com.example.demo.LogIn;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogInController {

    @GetMapping("/")
    public String getLogIn(Model model) {
        return "LogIn";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "Register";
    }
}