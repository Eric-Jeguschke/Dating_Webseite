package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import com.example.demo.NutzerBild.NutzerBild;
import com.example.demo.NutzerBild.NutzerBildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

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
            @RequestParam String geschlecht,
            @RequestParam LogIn eMail,
            @RequestParam("file") MultipartFile file) {
        service.saveProfil(vorname, nachname, alter, wohnort, geschlecht, eMail, file);
    }

    @PostMapping("/hasChat")
    public boolean hasChat(@RequestBody NutzerProfil nutzerProfil) {
        return service.hasChat(nutzerProfil.getNutzerID());
    }
}