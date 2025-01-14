package com.example.demo.Match;

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.sun.jna.platform.win32.WinDef;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

@Service
public class MatchService {

    @Autowired
    private MatchRepository match;
    @Autowired
    private NutzerProfilRepository nutzer;
    @Autowired
    private ChatRepository chat;
    @Autowired
    private NutzerFilterRepository nutzerFilterRepository;
    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    public Boolean findMatch(NutzerFilter sucher) {
        List<Match> gefunden = match.findMatchOhneZweitenNutzer();
        List<Integer> nutzerIDs = gefunden.stream().map(Match::getNutzerID1).toList();
        for (Integer nutzerID : nutzerIDs) {
            Optional<NutzerProfil> optinal =  nutzer.findById(nutzerID);
            NutzerProfil nutzerr = null;
            if (optinal.isPresent()) {
                nutzerr = optinal.get();
            } else {
                System.out.println("FEHLER: Optinal is empty");
                return false;
            }
            System.out.println(nutzerr.getGeschlecht().equals(sucher.getGeschlecht()) &&
                    nutzerr.getNutzerAlter() >= sucher.getAlterVon() &&
                    nutzerr.getNutzerAlter() <= sucher.getAlterBis() &&
                    nutzerr.getWohnort().equals(sucher.getWohnort()));
            if (nutzerr.getGeschlecht().equals(sucher.getGeschlecht()) &&
                    nutzerr.getNutzerAlter() >= sucher.getAlterVon() &&
                    nutzerr.getNutzerAlter() <= sucher.getAlterBis() &&
                    nutzerr.getWohnort().equals(sucher.getWohnort())) {

                NutzerFilter nutzerrFilter = nutzerFilterRepository.findNutzerFilterByNutzer(nutzerr).orElse(null);
                NutzerProfil sucherProfil = sucher.getNutzer();
                if (sucherProfil.getGeschlecht().equals(nutzerrFilter.getGeschlecht()) &&
                        sucherProfil.getNutzerAlter() >= nutzerrFilter.getAlterVon() &&
                        sucherProfil.getNutzerAlter() <= nutzerrFilter.getAlterBis() &&
                        sucherProfil.getWohnort().equals(nutzerrFilter.getWohnort()) &&
                        sucherProfil.getBeziehungstyp().equals(nutzerrFilter.getBeziehungstyp())) {
                    match.delete(gefunden.get(nutzerIDs.indexOf(nutzerID)));
                    Chat newChat = Chat.chat();
                    chat.save(newChat);
                    Match matchgefunden = Match.match(nutzerID, sucher.getNutzer().getNutzerID(), 0, newChat);
                    match.save(matchgefunden);
                    return true;
                }
            }
        }
        Match match = Match.match(sucher.getNutzer().getNutzerID(), -1, 0, null);
        this.match.save(match);
        return false;
    }

    public void nutzerFilterSpeichern(NutzerFilter nutzerFilter) {
        NutzerProfil nutzerProfil = nutzerProfilRepository.findById(nutzerFilter.getNutzer().getNutzerID())
                .orElseThrow(() -> new RuntimeException("NutzerProfil not found"));
        nutzerFilter.setNutzer(nutzerProfil);
        NutzerFilter filterd = nutzerFilterRepository.findNutzerFilterByNutzer(nutzerProfil);
        if (filterd != null) {
            nutzerFilter.setFilterID(filterd.getFilterID());
        }
        nutzerFilterRepository.save(nutzerFilter);
    }
}
