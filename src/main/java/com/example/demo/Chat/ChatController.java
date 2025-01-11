package com.example.demo.Chat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// von Paul Kretzschmar

@Controller
public class ChatController {

    private final ChatService service;

    @Autowired
    public ChatController(ChatService chatService) {
        this.service = chatService;
    }

    @GetMapping("/chat")
    public String getChat(@RequestParam("id") int chatId, Model model) {
        model.addAttribute("chatpartner", service.getPartner(chatId));
        model.addAttribute("partnerbild", "/images/Profil.png" /*service.getPartner().getProfilbild())*/); // getProfilbild existiert noch nicht
        model.addAttribute("nachrichten", service.getNachrichten(chatId));
        return "Chat";
    }
}