package com.example.demo.Chat;

import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtMinimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
        Nachricht nachricht = service.makeNachricht(chatId, message);
        service.saveNachricht(nachricht);
        return service.getNachrichtenMinimal(chatId);
    }

    @GetMapping("/messages")
    public List<NachrichtMinimal> getChatNachrichten(@RequestParam("id") int chatId) {
        return service.getNachrichtenMinimal(chatId);
    }
}