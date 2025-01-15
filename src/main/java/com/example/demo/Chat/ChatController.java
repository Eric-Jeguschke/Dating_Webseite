package com.example.demo.Chat;

import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

// von Paul Kretzschmar

@CrossOrigin
@Controller
public class ChatController {

    private final ChatService service;

    @Autowired
    public NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    public MatchRepository matchRepository;

    @Autowired
    public ChatController(ChatService chatService) {
        this.service = chatService;
    }

    @GetMapping("/chat")
    public String getChat(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println(userEmail + " ist der Benutzer");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil == null) {
            throw new RuntimeException("Nutzer nicht gefunden");
        }
        int nutzerID = nutzerProfil.getNutzerID();
        List<Match> byNutzerID1 = matchRepository.findByNutzerID1(nutzerID);
        List<Match> byNutzerID2 = matchRepository.findByNutzerID2(nutzerID);
        byNutzerID1.addAll(byNutzerID2);
        if (byNutzerID1.isEmpty()) {
            throw new RuntimeException("Kein Chat vorhanden");
        }
        int chatId = byNutzerID1.get(0).getChat().getChatID();
        NutzerProfil chatpartner = service.getPartner(chatId, userEmail);
        model.addAttribute("chatpartner", chatpartner);
        model.addAttribute("partnerbild", service.getBild(chatpartner));
        model.addAttribute("blur", service.getBildenthuellungsstatus(chatId));
        model.addAttribute("chatId", chatId);
        return "Chat";
    }
}