package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/show")
    public String showIceBreaker(Model model, HttpSession session) {
        IceBreakerFrage iceBreakerFrage = (IceBreakerFrage) session.getAttribute("iceBreakerFrage");
        model.addAttribute("iceBreakerFrage", iceBreakerFrage);
        return "IceBreakerFrage";
    }

    @PostMapping("/save")
    public String saveIceBreaker(@RequestParam String antwort, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        IceBreakerFrage updatedFrage = service.saveIceBreakerService(antwort, session, userEmail);
        if (updatedFrage == null) {
            return "redirect:/home";
        }

        System.out.println("IceBreaker-Antwort gespeichert: " + antwort);
        return "redirect:/chat";
    }

    @GetMapping("/newIceBreaker")
    public String newIceBreakerChat(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        service.newIceBreakerChatService(userEmail, model, session);
        return "redirect:/iceBreakerFrage/show";
    }

    @GetMapping("/checkIceBreakerNew")
    public ResponseEntity<String> checkIceBreakerNew(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        String response = service.checkIceBreakerNewService(model, session, userEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/newIceBreakerHome")
    public String isIceBreakerAlreadyCreated(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        IceBreakerFrage frage = service.newIceBreakerHomeService(userEmail, model, session);
        if (frage == null) {
            return "redirect:/home";
        }

        return "redirect:/iceBreakerFrage/show";
    }
}
