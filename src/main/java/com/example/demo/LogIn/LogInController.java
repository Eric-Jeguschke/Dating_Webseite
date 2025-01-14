package com.example.demo.LogIn;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@Controller
public class LogInController {

    LogInService service;

    @Autowired
    public LogInController(LogInService service) {
        this.service = service;
    }


    @GetMapping("/login")
    public String getLogIn() {
        return "LogIn";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new LogIn());
        return "Register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") LogIn user, Model model) {
        if (service.register(user)) {
            return "redirect:/Login";
        } else {
            model.addAttribute("error", "E-Mail bereits registriert");
            return "Register";
        }
    }

}