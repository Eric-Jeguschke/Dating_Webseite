package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.LogIn.Login;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// von Paul Kretzschmar

@Service
public class ChatService {

    private final ChatRepository repository;

    public ChatService(ChatRepository chatRepository) {
        this.repository = chatRepository;
    }

    public NutzerProfil getPartner() {
        return NutzerProfil.nutzerProfil("filip", "neugebauer", 20, "männlich", "lübeck", Login.loginDaten("dummy", "dummy"));
    }

    public List<ChatNachricht> getNachrichten() {
        List<ChatNachricht> nachrichten = new ArrayList<>();
        return nachrichten;
    }
}