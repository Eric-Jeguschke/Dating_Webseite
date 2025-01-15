package com.example.demo.Chat;

import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public String getChat(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println(userEmail + " ist der Benutzer");
        int chatId = service.getChatId(userEmail);
        if (chatId == -1) {
            return "redirect:/home";
        }
        NutzerProfil chatpartner = service.getPartner(chatId, userEmail);
        model.addAttribute("chatpartner", chatpartner);
        model.addAttribute("blur", service.getBildenthuellungsstatus(chatId));
        model.addAttribute("chatId", chatId);
        return "Chat";
    }

    @GetMapping("img/{chatpartnerId}")
    @ResponseBody
    public ResponseEntity<byte[]> getBild(@PathVariable String chatpartnerId) {
        int partnerId = Integer.parseInt(chatpartnerId);
        return service.getBild(partnerId);
    }
}