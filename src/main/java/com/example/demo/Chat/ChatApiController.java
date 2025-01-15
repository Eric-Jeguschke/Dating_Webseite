package com.example.demo.Chat;

import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtMinimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

// Autor: Paul Kretzschmar

@RestController
@RequestMapping("/api/chat")
public class ChatApiController {

    private final ChatService service;

    @Autowired
    public ChatApiController(ChatService chatService) {
        this.service = chatService;
    }

    @PostMapping("/send")
    public List<NachrichtMinimal> sendChatNachricht(@RequestParam("id") int chatId, @RequestParam("message") String message) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        System.out.println(userEmail + " ist der Benutzer");
        Nachricht nachricht = service.makeNachricht(chatId, message, userEmail);
        service.saveNachricht(nachricht);
        return service.getNachrichtenMinimal(chatId);
    }

    @GetMapping("/messages")
    public List<NachrichtMinimal> getChatNachrichten(@RequestParam("id") int chatId) {
        return service.getNachrichtenMinimal(chatId);
    }

    @DeleteMapping("/delete")
    public void deleteMatch(@RequestParam("id") int chatId) {
        service.deleteMatch(chatId);
    }

    @GetMapping("/blur/{chatId}")
    public ResponseEntity<Integer> getBlur(@PathVariable int chatId) {
        int blur = service.getBildenthuellungsstatus(chatId);
        return ResponseEntity.ok(blur);
    }
}