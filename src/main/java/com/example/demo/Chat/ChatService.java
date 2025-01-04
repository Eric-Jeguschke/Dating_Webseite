package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    private final ChatRepository repository;

    public ChatService(ChatRepository chatRepository) {
        this.repository = chatRepository;
    }

    public NutzerProfil getPartner() {
        return null;
    }

    public List<ChatNachricht> getNachrichten() {
        return new ArrayList<>();
    }

    public List<IceBreakerFrage> getFragen() {
        return new ArrayList<>();
    }
}