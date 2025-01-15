package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatService;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.example.demo.NutzerProfil.NutzerProfilService;
import jakarta.servlet.http.HttpSession;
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

    @Autowired
    private ChatService chatService;


    @PostMapping("/save")
    public String saveIceBreaker(@RequestParam String antwort, HttpSession session) {
        IceBreakerFrage iceBreakerFrage = (IceBreakerFrage) session.getAttribute("iceBreakerFrage");

        if (iceBreakerFrage == null) {
            return "redirect:/home";
        }

        if (!iceBreakerFrage.getAntwort().isEmpty()) {
            iceBreakerFrage.setAntwort2(antwort);
        } else {
            iceBreakerFrage.setAntwort(antwort);
        }
        service.saveIceBreakerFrage(iceBreakerFrage);
        System.out.println("IceBreaker-Antwort gespeichert: " + antwort);

        return "redirect:/chat";
    }

    @GetMapping("/newIceBreaker")
    public String newIceBreakerChat(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        IceBreakerFrage iceBreakerFrageNew = service.newIceBreakerFrageChat(chat);

        model.addAttribute("iceBreakerFrage", iceBreakerFrageNew);
        return "IceBreakerFrage";
    }

}