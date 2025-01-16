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

    @Autowired
    private NutzerProfilService nutzerProfilService;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private ChatService chatService;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private IceBreakerFrageRepository iceBreakerFrageRepository;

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

        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        IceBreakerFrage iceBreakerFrage = (IceBreakerFrage) session.getAttribute("iceBreakerFrage");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        if (iceBreakerFrage == null || match == null || nutzerProfil == null) {
            return "redirect:/home";
        }


        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            iceBreakerFrage = iceBreakerFrageRepository.findById(iceBreakerFrage.getIceBreakerFrageID()).orElse(null);
            assert iceBreakerFrage != null;
            iceBreakerFrage.setAntwort(antwort);
        } else {
            iceBreakerFrage = iceBreakerFrageRepository.findById(iceBreakerFrage.getIceBreakerFrageID()).orElse(null);
            assert iceBreakerFrage != null;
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
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        model.addAttribute("iceBreakerFrage", iceBreakerFrageNew);
        session.setAttribute("iceBreakerFrage", iceBreakerFrageNew);

        if (nutzerProfil != null) {
            session.setAttribute("nutzerProfilID", nutzerProfil.getNutzerID());
        }
        return "redirect:/iceBreakerFrage/show";
    }

    @GetMapping("/checkIceBreakerNew")
    public ResponseEntity<String> checkIceBreakerNew(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);


        if (chat == null || nutzerProfil == null || match == null) {
            return ResponseEntity.ok("/home");
        }
        List<IceBreakerFrage> iceBreakerFragen = service.allIceBreakerChat(chat);

        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort().isEmpty()) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    session.setAttribute("iceBreakerFrage", frage);
                    return ResponseEntity.ok("IceBreakerFrage");
                }
            }
        } else {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort2().isEmpty()) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    session.setAttribute("iceBreakerFrage", frage);
                    return ResponseEntity.ok("IceBreakerFrage");
                }
            }
        }
        return ResponseEntity.ok("/chat");
    }

    @GetMapping("/newIceBreakerHome")
    public String isIceBreakerAlreadyCreated(Model model, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        if (chat == null || nutzerProfil == null || match == null) {
            return "redirect:/home";
        }

        List<IceBreakerFrage> iceBreakerFragen = service.allIceBreakerChat(chat);

        IceBreakerFrage existingIceBreakerFrage = null;

        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort().isEmpty()) {
                    existingIceBreakerFrage = frage;
                }
            }
        } else {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort2().isEmpty()) {
                    existingIceBreakerFrage = frage;
                }
            }
        }
        if (existingIceBreakerFrage != null) {
            model.addAttribute("iceBreakerFrage", existingIceBreakerFrage.getFrage());
            session.setAttribute("iceBreakerFrage", existingIceBreakerFrage);
            return "redirect:/iceBreakerFrage/show";
        } else {
            IceBreakerFrage newIceBreakerFrage = service.newIceBreakerFrageChat(chat);
            model.addAttribute("iceBreakerFrage", newIceBreakerFrage);
            session.setAttribute("iceBreakerFrage", newIceBreakerFrage);
            return "redirect:/iceBreakerFrage/show";
        }
    }
}