package com.example.demo.Chat;

import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.ChatNachricht.ChatNachrichtRepository;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.IceBreakerFrage.IceBreakerFrageRepository;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtMinimal;
import com.example.demo.Nachricht.NachrichtRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.example.demo.NutzerProfil.NutzerProfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.util.Tuple;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.NoSuchElementException;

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

    @Autowired
    private final MatchRepository matchRepository;

    @Autowired
    private final NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private final NutzerProfilService nutzerProfilService;

    public ChatService(ChatRepository chatRepository, NachrichtRepository nachrichtRepository,
                       IceBreakerFrageRepository iceBreakerFrageRepository,
                       ChatNachrichtRepository chatNachrichtRepository, MatchRepository matchRepository,
                       NutzerProfilRepository nutzerProfilRepository, NutzerProfilService nutzerProfilService) {
        this.chatRepository = chatRepository;
        this.nachrichtRepository = nachrichtRepository;
        this.iceBreakerFrageRepository = iceBreakerFrageRepository;
        this.chatNachrichtRepository = chatNachrichtRepository;
        this.matchRepository = matchRepository;
        this.nutzerProfilRepository = nutzerProfilRepository;
        this.nutzerProfilService = nutzerProfilService;
    }

    public NutzerProfil getPartner(int chatId, String userEmail) {
        return getPartnerTuple(chatId, userEmail)._2();
    }

    public ResponseEntity<byte[]> getBild(int partnerId) {
        NutzerProfil chatpartner = nutzerProfilRepository.findById(partnerId).get();
        String email = chatpartner.geteMail().getEmail();
        if (nutzerProfilService.getBild(email).isPresent()) {
            return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
                    .body(nutzerProfilService.getBild(email).get().getBild());
        } else {
            Path path = Paths.get("src/main/resources/static/images/Profil.png");
            try {
                return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(Files.readAllBytes(path));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public int getBildenthuellungsstatus(int chatId) {
        // ist unzuverlässig, weil css px nutzt und es auf die auflösung des bildes ankommt
        int prozent = getNachrichtenUnsorted(chatId).size();
        if (prozent > 100) {
            prozent = 100;
        }
        return 10 - (prozent / 10);
    }

    public List<Nachricht> getNachrichten(int chatId) {
        List<Nachricht> nachrichten = getNachrichtenUnsorted(chatId);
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

    public List<Nachricht> getNachrichtenUnsorted(int chatId) {
        Chat chat = getChatById(chatId);
        return nachrichtRepository.findAllByChat(chat);
    }

    public List<NachrichtMinimal> getNachrichtenMinimal(int chatId) {
        return getNachrichten(chatId).stream()
                .map(nachricht -> NachrichtMinimal.fromNachricht(nachricht, chatId)).toList();
    }

    public Nachricht makeNachricht(int chatId, String message, String userEmail) {
        Chat chat = getChatById(chatId);
        int sender = getPartnerTuple(chatId, userEmail)._1().getNutzerID();
        ChatNachricht chatNachricht = ChatNachricht.chatNachricht(message);
        saveChatNachricht(chatNachricht);
        return Nachricht.chatnachrichten(Time.valueOf(LocalTime.now()),
                Date.valueOf(LocalDate.now()), sender, chat, chatNachricht, null);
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

    public void deleteMatch(int chatId) {
        Chat chat = chatRepository.findById(chatId).orElseThrow(() -> new NoSuchElementException("chat: " + chatId));
        List<Nachricht> nachrichten = nachrichtRepository.findAllByChat(chat);
        if (nachrichten != null && !nachrichten.isEmpty()) {
            nachrichtRepository.deleteAll(nachrichten);
        }
        Match match = matchRepository.findByChat(chat);
        if (match != null) {
            matchRepository.delete(match);
        }
    }

    public Tuple<NutzerProfil, NutzerProfil> getPartnerTuple(int chatId, String userEmail) {
        Match match = getMatchByChat(chatId);
        NutzerProfil eins = nutzerProfilRepository.findById(match.getNutzerID1()).orElseThrow();
        NutzerProfil zwei = nutzerProfilRepository.findById(match.getNutzerID2()).orElseThrow();
        String ersteEmail = eins.geteMail().getEmail();
        if (ersteEmail.equals(userEmail)) {
            System.out.println(zwei.getVorname() + " ist der Partner");
            return new Tuple<>(eins, zwei);
        } else {
            System.out.println(eins.getVorname() + " ist der Partner");
            return new Tuple<>(zwei, eins);
        }
    }

    public Match getMatchByChat(int chatId) {
        Chat chat = getChatById(chatId);
        return matchRepository.findByChat(chat);
    }

    public int getChatId(String userEmail) {
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil == null) {
            throw new RuntimeException("Nutzer nicht gefunden");
        }
        int nutzerID = nutzerProfil.getNutzerID();
        List<Match> byNutzerID1 = matchRepository.findByNutzerID1(nutzerID);
        List<Match> byNutzerID2 = matchRepository.findByNutzerID2(nutzerID);
        byNutzerID1.addAll(byNutzerID2);
        if (byNutzerID1.isEmpty()) {
            return -1;
        }
        System.out.println(byNutzerID1);
        Chat chat = byNutzerID1.get(0).getChat();
        if(chat == null) {
            return -1;
        }
        return chat.getChatID();
    }
}