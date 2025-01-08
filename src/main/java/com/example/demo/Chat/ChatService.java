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

        // Beispiel-Daten für Testzwecke
        Nachricht nachricht1 = Nachricht.chatnachrichten(
                Time.valueOf("10:15:00"),
                Date.valueOf("2025-01-08"),
                "Filip",
                null // Chat-Objekt kann hier null sein, wenn nicht benötigt
        );

        Nachricht nachricht2 = Nachricht.chatnachrichten(
                Time.valueOf("10:20:00"),
                Date.valueOf("2025-01-08"),
                "Paul",
                null
        );

        ChatNachricht chatNachricht1 = new ChatNachricht();
        chatNachricht1.setText("Hallo Filip! Wie geht's?");
        chatNachricht1.setNachricht(nachricht1);

        ChatNachricht chatNachricht2 = new ChatNachricht();
        chatNachricht2.setText("Hallo Paul! Alles gut, danke. Und bei dir?");
        chatNachricht2.setNachricht(nachricht2);

        IceBreakerFrage iceBreakerFrage = IceBreakerFrage.iceBreakerFrage(
                "Was ist dein Lieblingsessen?",
                "Pizza"
        );

        iceBreakerFrage.setAntwort2("Sushi");
        iceBreakerFrage.setChatnachrichten(nachricht1);

        // Nachrichten hinzufügen
        nachrichten.add(nachricht1);
        nachrichten.add(nachricht2);

        return nachrichten;
    }
}