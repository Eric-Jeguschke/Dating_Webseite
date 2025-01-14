package com.example.demo.LogIn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@CrossOrigin
@Controller
public class LogInController {



    LogInService service;

    @Autowired
    public LogInController(LogInService service) {
        this.service = service;
    }


    @GetMapping("/")
    public String getLogIn() {
        return "LogIn";
    }

    @PostMapping("/login")
    public String loginUser(String eMail, String passwort, Model model) {
        if (service.login(eMail, passwort)) {
            return "redirect:/Home";
        } else {
            model.addAttribute("error", "Falsche E-Mail oder Passwort");
            return "LogIn";
        }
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

    @GetMapping("/login")
    public String login() {
        return "LogIn";
    }
}