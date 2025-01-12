package com.example.demo.Chat;

import com.example.demo.Nachricht.Nachricht;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatApiController {

    private final ChatService service;

    @Autowired
    public ChatApiController(ChatService chatService) {
        this.service = chatService;
    }

    @PostMapping("/send")
    public List<Nachricht> sendChatNachricht(@RequestParam("id") int chatId, @RequestParam("message") String message) {
        Nachricht nachricht = service.makeNachricht(chatId, message);
        service.saveNachricht(nachricht);
        return service.getNachrichten(chatId);
    }

    @GetMapping("/messages")
    public List<Nachricht> getChatNachrichten(@RequestParam("id") int chatId) {
        return service.getNachrichten(chatId);
    }
}