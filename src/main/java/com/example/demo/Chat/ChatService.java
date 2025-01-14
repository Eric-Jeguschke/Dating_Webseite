package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.ChatNachricht.ChatNachrichtRepository;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.IceBreakerFrage.IceBreakerFrageRepository;
import com.example.demo.LogIn.LogIn;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtMinimal;
import com.example.demo.Nachricht.NachrichtRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

// von Paul Kretzschmar

@Service
public class ChatService {

    @Autowired
    private final ChatRepository chatRepository;

    @Autowired
    private final NachrichtRepository nachrichtRepository;

    @Autowired
    private final IceBreakerFrageRepository iceBreakerFrageRepository;

    @Autowired
    private final ChatNachrichtRepository chatNachrichtRepository;

    public ChatService(ChatRepository chatRepository, NachrichtRepository nachrichtRepository,
                       IceBreakerFrageRepository iceBreakerFrageRepository,
                       ChatNachrichtRepository chatNachrichtRepository) {
        this.chatRepository = chatRepository;
        this.nachrichtRepository = nachrichtRepository;
        this.iceBreakerFrageRepository = iceBreakerFrageRepository;
        this.chatNachrichtRepository = chatNachrichtRepository;
    }

    public NutzerProfil getPartner(int chatId) {
        // nur zu testzwecken
        return NutzerProfil.nutzerProfil("filip", "neugebauer", 19, "Freunde",
                "männlich", "lübeck", LogIn.logInDaten("dummy", "dummy"));
    }

    public String getBild(int chatId) {
        return "/images/Profil.png";
    }

    public List<Nachricht> getNachrichten(int chatId) {
        Chat chat = getChatById(chatId);
        // generateTestNachrichten(chat);
        List<Nachricht> nachrichten = nachrichtRepository.findAllByChat(chat);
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

    public List<NachrichtMinimal> getNachrichtenMinimal(int chatId) {
        return getNachrichten(chatId).stream()
                .map(nachricht -> NachrichtMinimal.fromNachricht(nachricht, chatId)).toList();
    }

    public Nachricht makeNachricht(int chatId, String message) {
        Chat chat = getChatById(chatId);
        ChatNachricht chatNachricht = ChatNachricht.chatNachricht(message);
        saveChatNachricht(chatNachricht);
        return Nachricht.chatnachrichten(Time.valueOf(LocalTime.now()),
                Date.valueOf(LocalDate.now()), 1, chat, chatNachricht, null);
    }

    public void saveNachricht(Nachricht nachricht) {
        nachrichtRepository.save(nachricht);
    }

    public void saveIceBreakerFrage(IceBreakerFrage iceBreakerFrage) {
        iceBreakerFrageRepository.save(iceBreakerFrage);
    }

    public void saveChatNachricht(ChatNachricht chatNachricht) {
        chatNachrichtRepository.save(chatNachricht);
    }

    public Chat getChatById(int chatId) {
        return chatRepository.findById(chatId).orElseThrow();
    }

    public void generateTestNachrichten(Chat chat) {
        ChatNachricht chatNachricht1 = new ChatNachricht();
        chatNachricht1.setText("hey philip, hast du dich beim namen vertippt?");
        ChatNachricht chatNachricht2 = new ChatNachricht();
        chatNachricht2.setText("ne, ich möchte mich jetzt mit f schreiben");
        IceBreakerFrage iceBreaker = IceBreakerFrage.iceBreakerFrage(
                "hier könnte erics frage stehen",
                "eric ist aber alkoholiker",
                "er selbst verneint es aber"
        );

        saveIceBreakerFrage(iceBreaker);
        saveChatNachricht(chatNachricht1);
        saveChatNachricht(chatNachricht2);

        Nachricht nachricht0 = Nachricht.chatnachrichten(
                Time.valueOf("10:10:00"), Date.valueOf("2025-01-08"),
                0, chat, null, iceBreaker);
        Nachricht nachricht1 = Nachricht.chatnachrichten(
                Time.valueOf("10:15:00"), Date.valueOf("2025-01-08"),
                1, chat, chatNachricht1, null);
        Nachricht nachricht2 = Nachricht.chatnachrichten(
                Time.valueOf("10:20:00"), Date.valueOf("2025-01-08"),
                2, chat, chatNachricht2, null);

        saveNachricht(nachricht0);
        saveNachricht(nachricht1);
        saveNachricht(nachricht2);
    }
}