package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtMinimal;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.example.demo.NutzerProfil.NutzerProfilService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@Controller
@RequestMapping("/iceBreakerFrage")
public class IceBreakerFrageController {

    @Autowired
    private IceBreakerFrageService service;

    @Autowired
    private NutzerProfilService nutzerProfilService;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;


    @PostMapping("/new")
    public String createNewIceBreaker(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil != null && nutzerProfilService.hasChat(nutzerProfil.getNutzerID())) {
            model.addAttribute("iceBreakerFrage", service.getNewIceBreakerFrage());
            return "IceBreakerFrage";
        }
        return "redirect:/home";
    }


    @PostMapping("/save")
    public String saveIceBreakerAnswer(@RequestParam String antwort) {
        // Hier kannst du die Antwort speichern oder weiterverarbeiten
        System.out.println("Erhaltene Antwort: " + antwort);
        return "Antwort erfolgreich gespeichert";
    }

    @PostMapping("/newIceBreakerFromChat")
    public String createNewIceBreakerFromChat(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil != null && nutzerProfilService.hasChat(nutzerProfil.getNutzerID())) {
            model.addAttribute("iceBreakerFrage", service.getNewIceBreakerFrage());
            return "IceBreakerFrage";
        }
        return "redirect:/home";
    }

}