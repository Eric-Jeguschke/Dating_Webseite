package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.Chat.ChatService;
import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.ChatNachricht.ChatNachrichtRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class IceBreakerFrageService {

    private final IceBreakerFrageRepository repository;
    private final ApplicationContext context;

    private IceBreakerFragePoolRepository poolRepository;

    @Autowired
    private NachrichtRepository nachrichtRepository;

    @Autowired
    private ChatService chatService;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    public IceBreakerFrageService(IceBreakerFrageRepository repository, ApplicationContext context) {
        this.repository = repository;
        this.context = context;
    }

    public IceBreakerFrage getNewIceBreakerFrage() {
        poolRepository = context.getBean(IceBreakerFragePoolRepository.class);
        int randomId = (int) (Math.random() * poolRepository.findMaxId()) + 1;
        IceBreakerFragePool iceBreakerFrage = poolRepository.findById(randomId).orElse(null);

        if (iceBreakerFrage != null) {
            IceBreakerFrage iceBreaker = IceBreakerFrage.iceBreakerFrage(iceBreakerFrage.getFrage(), "", "");
            repository.save(iceBreaker);
            return iceBreaker;
        } else {
            return IceBreakerFrage.iceBreakerFrage("Keine Frage gefunden!", "", "");
        }
    }


    public IceBreakerFrage newIceBreakerFrageChat(Chat chat) {
        IceBreakerFrage frage = getNewIceBreakerFrage();
        nachrichtRepository.save(Nachricht.chatnachrichten(
                Time.valueOf(LocalTime.now()),
                Date.valueOf(LocalDate.now()),
                0,
                chat,
                null,
                frage));
        return frage;
    }

    public IceBreakerFrage saveIceBreakerFrage(IceBreakerFrage iceBreakerFrage) {
        return repository.save(iceBreakerFrage);
    }

    public List<IceBreakerFrage> allIceBreakerChat(Chat chat) {
        List<Nachricht> nachrichten = nachrichtRepository.findAllByChat(chat);
        List<IceBreakerFrage> iceBreakerFragen = new ArrayList<>();

        for (Nachricht nachricht : nachrichten) {
            if (nachricht.getIcebreaker() != null) {
                iceBreakerFragen.add(nachricht.getIcebreaker());
            }
        }

        return iceBreakerFragen;
    }

    public boolean chatNewIceBreakerService(int nutzerID, boolean status) {
        if(!status) {
            return false;
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        int id = chatService.getChatId(userEmail);
        if (id == -1) {
            return false;
        }

        Chat chat = chatService.getChatById(id);
        if (chat == null) {
            return false;
        }
        Match match = matchRepository.findByChat(chat);

        List<IceBreakerFrage> iceBreakerFragen = allIceBreakerChat(chat);
        if (match == null || iceBreakerFragen.size() >= 2) {
            return false;
        }
        if (match.getNutzerID1() == nutzerID) {
            if (iceBreakerFragen.isEmpty() || iceBreakerFragen.get(0).getAntwort().isEmpty() ) {
                return true;
            }
        } else {
            if (iceBreakerFragen.isEmpty() || iceBreakerFragen.get(0).getAntwort2().isEmpty() ) {
                return true;
            }
        }
        return false;
    }

    public IceBreakerFrage saveIceBreakerService(String antwort, HttpSession session, String userEmail) {
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        IceBreakerFrage iceBreakerFrage = (IceBreakerFrage) session.getAttribute("iceBreakerFrage");
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        if (iceBreakerFrage == null || match == null || nutzerProfil == null) {
            return null;
        }

        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            iceBreakerFrage = repository.findById(iceBreakerFrage.getIceBreakerFrageID()).orElse(null);
            assert iceBreakerFrage != null;
            iceBreakerFrage.setAntwort(antwort);
        } else {
            iceBreakerFrage = repository.findById(iceBreakerFrage.getIceBreakerFrageID()).orElse(null);
            assert iceBreakerFrage != null;
            iceBreakerFrage.setAntwort2(antwort);
        }
        return saveIceBreakerFrage(iceBreakerFrage);
    }

    public IceBreakerFrage newIceBreakerChatService(String userEmail, Model model, HttpSession session) {
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        IceBreakerFrage iceBreakerFrageNew = newIceBreakerFrageChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        model.addAttribute("iceBreakerFrage", iceBreakerFrageNew);
        session.setAttribute("iceBreakerFrage", iceBreakerFrageNew);

        if (nutzerProfil != null) {
            session.setAttribute("nutzerProfilID", nutzerProfil.getNutzerID());
        }

        return iceBreakerFrageNew;
    }

    public String checkIceBreakerNewService(Model model, HttpSession session, String userEmail) {
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        if (chat == null || nutzerProfil == null || match == null) {
            return "/home";
        }

        List<IceBreakerFrage> iceBreakerFragen = allIceBreakerChat(chat);

        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort().isEmpty()) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    session.setAttribute("iceBreakerFrage", frage);
                    return "IceBreakerFrage";
                }
            }
        } else {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort2().isEmpty()) {
                    model.addAttribute("iceBreakerFrage", frage.getFrage());
                    session.setAttribute("iceBreakerFrage", frage);
                    return "IceBreakerFrage";
                }
            }
        }

        return "/chat";
    }

    public IceBreakerFrage newIceBreakerHomeService(String userEmail, Model model, HttpSession session) {
        Chat chat = chatService.getChatById(chatService.getChatId(userEmail));
        Match match = matchRepository.findByChat(chat);
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);

        if (chat == null || nutzerProfil == null || match == null) {
            return null;
        }

        List<IceBreakerFrage> iceBreakerFragen = allIceBreakerChat(chat);
        IceBreakerFrage existingIceBreakerFrage = null;

        if (match.getNutzerID1() == nutzerProfil.getNutzerID()) {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort().isEmpty()) {
                    existingIceBreakerFrage = frage;
                }
            }
        } else {
            for (IceBreakerFrage frage : iceBreakerFragen) {
                if (frage.getAntwort2().isEmpty()) {
                    existingIceBreakerFrage = frage;
                }
            }
        }

        if (existingIceBreakerFrage != null) {
            model.addAttribute("iceBreakerFrage", existingIceBreakerFrage.getFrage());
            session.setAttribute("iceBreakerFrage", existingIceBreakerFrage);
            return existingIceBreakerFrage;
        } else {
            IceBreakerFrage newIceBreakerFrage = newIceBreakerFrageChat(chat);
            model.addAttribute("iceBreakerFrage", newIceBreakerFrage);
            session.setAttribute("iceBreakerFrage", newIceBreakerFrage);
            return newIceBreakerFrage;
        }
    }
}
