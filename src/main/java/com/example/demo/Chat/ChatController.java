package com.example.demo.Chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// von Paul Kretzschmar

@Controller
public class ChatController {

    private final ChatService service;

    @Autowired
    public ChatController(ChatService chatService) {
        this.service = chatService;
    }

    @GetMapping("/chat")
    public String getChat(Model model) {
        model.addAttribute("chatpartner", service.getPartner());
        model.addAttribute("partnerbild", "/images/Profil.png" /*service.getPartner().getProfilbild())*/); // getProfilbild existiert noch nicht
        model.addAttribute("nachrichten", service.getNachrichten(0));
        return "Chat";
    }
}