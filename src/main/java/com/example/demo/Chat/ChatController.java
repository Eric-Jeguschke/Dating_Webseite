package com.example.demo.Chat;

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

// von Paul Kretzschmar

@CrossOrigin
@Controller
public class ChatController {

    private final ChatService service;

    @Autowired
    public ChatController(ChatService chatService) {
        this.service = chatService;
    }

    @GetMapping("/chat")
    public String getChat(@RequestParam("id") int chatId, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println(userEmail + " ist der Benutzer");
        NutzerProfil chatpartner = service.getPartner(chatId, userEmail);
        model.addAttribute("chatpartner", chatpartner);
        model.addAttribute("partnerbild", service.getBild(chatpartner));
        model.addAttribute("chatId", chatId);
        return "Chat";
    }
}