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
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

@Service
public class MatchService {

    @Autowired
    private MatchRepository match;
    private NutzerProfilRepository nutzer;

    public Boolean findMatch(NutzerFilter sucher) {
        List<Match> gefunden = match.findMatchOhneZweitenNutzer();
        System.out.println(gefunden);
        List<Integer> nutzerIDs = gefunden.stream().map(Match::getNutzerID1).toList();
        System.out.println(nutzerIDs);
        System.out.println(nutzerIDs);
        System.out.println(nutzerIDs);
        System.out.println(nutzerIDs);
        System.out.println(nutzerIDs);
        for (Integer nutzerID : nutzerIDs) {
            NutzerProfil nutzerr =  nutzer.findById(String.valueOf(nutzerID)).get();
            if (nutzerr.getGeschlecht().equals(sucher.getGeschlecht()) &&
                    nutzerr.getAlterNutzer() > sucher.getAlterVon() &&
                    nutzerr.getAlterNutzer() < sucher.getAlterBis() &&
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
