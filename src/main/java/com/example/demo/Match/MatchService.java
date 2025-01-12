package com.example.demo.Match;

import com.example.demo.Chat.Chat;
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

    public Boolean findMatch(NutzerFilter sucher) {
        List<Match> gefunden = match.findMatchOhneZweitenNutzer();
        System.out.println(gefunden);
        List<Integer> nutzerIDs = gefunden.stream().map(Match::getNutzerID1).toList();
        System.out.println(nutzerIDs);
        for (Integer nutzerID : nutzerIDs) {
            Optional<NutzerProfil> optinal =  nutzer.findById(nutzerID);
            NutzerProfil nutzerr = null;
            if (optinal.isPresent()) {
                nutzerr = optinal.get();
            } else {
                System.out.println("FEHLER: Optinal is empty");
                return false;
            }
            System.out.println(nutzerr);
            System.out.println(sucher);
            System.out.println(nutzerr.getGeschlecht().equals(sucher.getGeschlecht()));
            System.out.println(nutzerr.getNutzerAlter() > sucher.getAlterVon());
            System.out.println(nutzerr.getNutzerAlter() < sucher.getAlterBis());
            System.out.println(nutzerr.getWohnort().equals(sucher.getWohnort()));
            if (nutzerr.getGeschlecht().equals(sucher.getGeschlecht()) &&
                    nutzerr.getNutzerAlter() > sucher.getAlterVon() &&
                    nutzerr.getNutzerAlter() < sucher.getAlterBis() &&
                    nutzerr.getWohnort().equals(sucher.getWohnort())) {
                //match.deleteMatchByNutzerID1(gefunden.getNutzerID());

                Match matchgefunden = Match.match(nutzerID, sucher.getNutzer().getNutzerID(), 0, Chat.chat());
                match.save(matchgefunden);
                return true;
            }
        }
        Match match = Match.match(sucher.getNutzer().getNutzerID(), -1, 0, null);
        this.match.save(match);
        return false;
    }

}
