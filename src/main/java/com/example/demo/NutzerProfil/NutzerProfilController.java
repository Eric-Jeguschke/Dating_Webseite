package com.example.demo.NutzerProfil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// von Fabian Düsterhöft

@Controller

public class NutzerProfilController {
    @Autowired
    private final NutzerProfilService service;

    public NutzerProfilController(NutzerProfilService service) {
        this.service = service;
    }
//
    //@GetMapping("/profil")
    //public String getProfil(@RequestParam("id" int profilId, Model model)) {
    //    return "Profil";
    //}

}