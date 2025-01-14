package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// von Fabian Düsterhöft

@CrossOrigin
@Controller
//@RequestMapping("/nutzerProfil")
public class NutzerProfilController {

    private final NutzerProfilService service;

    @Autowired
    public NutzerProfilController(NutzerProfilService service) {
        this.service = service;
    }

    @GetMapping("/profil")
    public String createNewNutzerProfil(Model model) {
        return "Profil";
    }

    @PostMapping("/save")
    public void saveProfil(
            @RequestParam String vorname,
            @RequestParam String nachname,
            @RequestParam int alter,
            @RequestParam String wohnort,
            @RequestParam String beziehungstyp,
            @RequestParam String geschlecht,
            @RequestParam LogIn eMail) {
        service.saveProfil(vorname, nachname, alter, wohnort, beziehungstyp, geschlecht, eMail);
    }
}