package com.example.demo.NutzerProfil;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NutzerProfilController {

    @GetMapping("/profil")
    public String getProfil() {
        return "Profil";
    }
}