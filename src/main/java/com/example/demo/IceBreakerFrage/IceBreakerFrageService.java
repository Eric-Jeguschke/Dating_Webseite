package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.ChatNachricht.ChatNachrichtRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class IceBreakerFrageService {

    private final IceBreakerFrageRepository repository;
    private final ApplicationContext context;
    // Context für Lazy Initialization

    private IceBreakerFragePoolRepository poolRepository;
    // PoolService wird erst bei Bedarf erstellt

    @Autowired
    private MatchRepository matchRepository;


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
            return  IceBreakerFrage.iceBreakerFrage("Keine Frage gefunden!", "", "");
        }
    }



    public String newIceBreakerFrageChat(int matchId, Chat chat) {
        Match match = matchRepository.findById(matchId).orElseThrow(() -> new IllegalArgumentException("Match nicht gefunden"));

    return "";
    }

}
