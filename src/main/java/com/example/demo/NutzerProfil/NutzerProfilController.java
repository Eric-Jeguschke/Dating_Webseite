package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

// von Fabian Düsterhöft

@Controller
@RequestMapping("/nutzerProfil")
public class NutzerProfilController {
    @Autowired
    private final NutzerProfilService service;

    public NutzerProfilController(NutzerProfilService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public void saveProfil(
            @RequestParam String vorname,
            @RequestParam String nachname,
            @RequestParam int alter,
            @RequestParam String wohnort,
            @RequestParam String beziehungstyp,
            @RequestParam String geschlecht,
            @RequestParam Login eMail) {
        service.saveProfil(vorname, nachname, alter, wohnort, beziehungstyp, geschlecht, eMail);
    }
}