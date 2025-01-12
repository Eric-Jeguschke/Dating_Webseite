package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.LogIn.Login;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// von Paul Kretzschmar

@Service
public class ChatService {

    @Autowired
    private final ChatRepository chatRepository;

    @Autowired
    private final NachrichtRepository nachrichtRepository;

    public ChatService(ChatRepository chatRepository, NachrichtRepository nachrichtRepository) {
        this.chatRepository = chatRepository;
        this.nachrichtRepository = nachrichtRepository;
    }

    public NutzerProfil getPartner(int chatId) {
        // nur zu testzwecken
        return NutzerProfil.nutzerProfil("filip", "neugebauer", 20, "männlich",
                                    "lübeck", Login.loginDaten("dummy", "dummy"));
    }

    public List<Nachricht> getNachrichten(int chatId) {
        // nur zu testzwecken
        List<Nachricht> nachrichten = new ArrayList<>();
        ChatNachricht chatNachricht1 = new ChatNachricht();
        chatNachricht1.setText("hey philip, hast du dich beim namen vertippt?");
        ChatNachricht chatNachricht2 = new ChatNachricht();
        chatNachricht2.setText("ne, ich möchte mich jetzt mit f schreiben?");
        IceBreakerFrage iceBreaker = IceBreakerFrage.iceBreakerFrage(
                "hier könnte erics frage stehen",
                "eric ist aber alkoholiker"
        );
        iceBreaker.setAntwort2("er selbst verneint es aber");

        Nachricht nachricht0 = Nachricht.chatnachrichten(
                Time.valueOf("10:10:00"), Date.valueOf("2025-01-08"),
                0, null, null, iceBreaker);
        Nachricht nachricht1 = Nachricht.chatnachrichten(
                Time.valueOf("10:15:00"), Date.valueOf("2025-01-08"),
                1, null, chatNachricht1, null);
        Nachricht nachricht2 = Nachricht.chatnachrichten(
                Time.valueOf("10:20:00"), Date.valueOf("2025-01-08"),
                2, null, chatNachricht2, null);

        nachrichten.add(nachricht0);
        nachrichten.add(nachricht1);
        nachrichten.add(nachricht2);
        Chat chat = getChatById(chatId);
        /*
        List<Nachricht> nachrichten2 = nachrichtRepository.findAllByChat(chat);
        nachrichten.addAll(nachrichten2);
         */
        nachrichten.sort((n1, n2) -> {
            int datumVergleich = n1.getDatum().compareTo(n2.getDatum());
            if (datumVergleich != 0) {
                return datumVergleich;
            } else {
                return n1.getZeitstempel().compareTo(n2.getZeitstempel());
            }
        });
        return nachrichten;
    }

    public Nachricht makeNachricht(int chatId, String message) {
        Chat chat = getChatById(chatId);
        ChatNachricht chatNachricht = ChatNachricht.chatNachricht(message);
        Nachricht nachricht = Nachricht.chatnachrichten(Time.valueOf(LocalTime.now()),
                Date.valueOf(LocalDate.now()), 1, chat, chatNachricht, null);
        return nachricht;
    }

    public void saveNachricht(Nachricht nachricht) {
        nachrichtRepository.save(nachricht);
    }

    public Chat getChatById(int chatId) {
        // return chatRepository.findById(chatId).orElseThrow();
        return null;
    }
}