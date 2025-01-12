package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.Nachricht.Nachricht;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
        model.addAttribute("chatId", chatId);
        return "Chat";
    }

    @PostMapping("/chat/send")
    public String sendChatNachricht(@RequestParam("id") int chatId,@RequestParam("message") String message) {
        try {
            Nachricht nachricht = service.makeNachricht(chatId, message);
            service.saveNachricht(nachricht);
            return "redirect:/chat?id=" + chatId;
        } catch (Exception e) {
            System.err.println("fehler beim senden der nachricht: " + e.getMessage());
            return "error";
        }
    }
}