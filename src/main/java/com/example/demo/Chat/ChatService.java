package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.LogIn.Login;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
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

    public List<Nachricht> getNachrichten() {
        List<Nachricht> nachrichten = new ArrayList<>();

        // nur zu testzwecken
        Nachricht nachricht0 = Nachricht.chatnachrichten(
                Time.valueOf("10:10:00"),
                Date.valueOf("2025-01-08"),
                0,
                null
        );
        Nachricht nachricht1 = Nachricht.chatnachrichten(
                Time.valueOf("10:15:00"),
                Date.valueOf("2025-01-08"),
                1,
                null
        );
        Nachricht nachricht2 = Nachricht.chatnachrichten(
                Time.valueOf("10:20:00"),
                Date.valueOf("2025-01-08"),
                2,
                null
        );
        ChatNachricht chatNachricht1 = new ChatNachricht();
        chatNachricht1.setText("hey philip, hast du dich beim namen vertippt?");
        chatNachricht1.setNachricht(nachricht1);
        ChatNachricht chatNachricht2 = new ChatNachricht();
        chatNachricht2.setText("ne, ich möchte mich jetzt mit f schreiben?");
        chatNachricht2.setNachricht(nachricht2);
        IceBreakerFrage iceBreaker = IceBreakerFrage.iceBreakerFrage(
                "hier könnte erics frage stehen",
                "eric ist aber alkoholiker"
        );
        iceBreaker.setAntwort2("er selbst verneint es aber");
        iceBreaker.setChatnachrichten(nachricht0);
        nachrichten.add(iceBreaker.getChatnachrichten());
        nachrichten.add(chatNachricht1.getNachricht());
        nachrichten.add(chatNachricht2.getNachricht());

        return nachrichten;
    }
}