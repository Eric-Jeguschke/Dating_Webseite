package com.example.demo.LogIn;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@CrossOrigin
@Controller
public class LogInController {

    @Autowired
    LogInService service;

    @Autowired
    private AuthenticationManager authenticationManager;


    @GetMapping({"/"})
    public String logInPage() {
        return "redirect:/login";
    }

    @GetMapping({"/login"})
    public String logInPage2(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!Objects.equals(authentication.getName(), "anonymousUser")) {
            return "redirect:/home";
        }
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