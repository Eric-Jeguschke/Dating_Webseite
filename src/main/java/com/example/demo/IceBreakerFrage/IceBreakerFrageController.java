package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatService;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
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

    @Autowired
    private MatchRepository matchRepository;


    @PostMapping("/save")
    public String saveIceBreaker(@RequestParam String antwort, HttpSession session) {
        IceBreakerFrage iceBreakerFrage = (IceBreakerFrage) session.getAttribute("iceBreakerFrage");
        Match match = (Match) session.getAttribute("match");
        int nutzerProfilID = (int) session.getAttribute("nutzerProfilID");

        if (iceBreakerFrage == null || match == null || nutzerProfilID == 0) {
            return "redirect:/home";
        }

        if (match.getNutzerID1() == nutzerProfilID) {
            iceBreakerFrage.setAntwort(antwort);
        } else {
            iceBreakerFrage.setAntwort2(antwort);
        }

        service.saveIceBreakerFrage(iceBreakerFrage);
        System.out.println("IceBreaker-Antwort gespeichert: " + antwort);

        return "redirect:/chat";
    }

    @GetMapping("/newIceBreaker")
    public String newIceBreakerChat(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        IceBreakerFrage iceBreakerFrageNew = service.newIceBreakerFrageChat(chat);
        Match match = matchRepository.findByChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        model.addAttribute("iceBreakerFrage", iceBreakerFrageNew);
        session.setAttribute("iceBreakerFrage", iceBreakerFrageNew);
        session.setAttribute("chat", chat);
        session.setAttribute("email", userEmail);
        session.setAttribute("match", match);
        if(nutzerProfil != null) {
            session.setAttribute("nutzerProfilID", nutzerProfil.getNutzerID());
        }
        return "IceBreakerFrage";
    }

    public String checkIceBreakerNew(Model model, HttpSession session) {
        Chat chat = (Chat) session.getAttribute("chat");
        Match match = (Match) session.getAttribute("match");
        int nutzerProfilID = (int) session.getAttribute("nutzerProfilID");
        String email = (String) session.getAttribute("email");

        if (chat == null || email == null || nutzerProfilID == 0 || match == null) {
            System.out.println("Es ist ein Fehler aufgetreten!");
            return "redirect:/home";
        }
        List<IceBreakerFrage> iceBreakerFragen = service.allIceBreakerChat(chat);

        if (match.getNutzerID1() == nutzerProfilID) {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort().equals("-1")) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    return "IceBreakerFrage";
                }
            }
        } else {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort2().equals("-1")) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    return "IceBreakerFrage";
                }
            }
        }
        return "Chat";
    }
}