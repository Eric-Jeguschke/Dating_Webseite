package com.example.demo.Match;

import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MatchService {

    @Autowired
    private MatchRepository match;

    public Boolean findMatch(NutzerFilter sucher) {
        NutzerProfil gefunden = match.findNutzerOhneMatchUndFilter(sucher.getAlterVon(), sucher.getAlterBis(), sucher.getGeschlecht(), sucher.getWohnort());
        if (gefunden != null) {
            match.deleteMatchByNutzerID1(gefunden.getNutzerID());
            Match matchgefunden = Match.match(gefunden.getNutzerID(), sucher.getNutzer().getNutzerID(), 0, null);
            match.save(matchgefunden);
            return true;
        } else {
            Match match = Match.match(sucher.getNutzer().getNutzerID(), -1, 0, null);
            this.match.save(match);
            return false;
        }
    }

}
