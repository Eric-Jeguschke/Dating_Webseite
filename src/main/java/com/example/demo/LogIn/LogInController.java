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


// von Eric Jeguschke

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
    public String registerUser(
            @RequestParam(required = false) String eMail,
            @RequestParam(required = false) String password,
            @RequestParam(required = false) String password2,
            Model model) {
        if (eMail.isEmpty() || password.isEmpty() || password2.isEmpty()) {
            model.addAttribute("error", "Bitte fülle alle Felder aus!");
            return "Register";
        } else if (!eMail.contains("@")) {
            model.addAttribute("error", "Ist das wirklich eine E-Mail Adresse? GANZ SICHER?");
            return "Register";
        } else if (service.register(eMail, password, password2, model)) {
            return "LogIn";
        } else {
            return "Register";
        }
    }
}
