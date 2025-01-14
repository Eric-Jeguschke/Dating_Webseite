package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NutzerProfilService {

    private final NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private MatchRepository matchRepository;

    public NutzerProfilService(NutzerProfilRepository repository) {
        this.nutzerProfilRepository = repository;
    }

    public void saveProfil(String vorname, String nachName, int alter,String beziehungstyp, String geschlecht, String wohnort, LogIn eMail){
        NutzerProfil profil = NutzerProfil.nutzerProfil(
                vorname,
                nachName,
                alter,
                geschlecht,
                beziehungstyp,
                wohnort,
                eMail);
        nutzerProfilRepository.save(profil);
    }

    public boolean hasChat(int id) {
        List<Match> matches = matchRepository.findByNutzerID1(id);
        List<Match> matche = matchRepository.findByNutzerID2(id);
        matches.addAll(matche);
        for (Match match : matches) {
            if (match.getNutzerID2() > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isInQueue(int id) {
        List<Match> matches = matchRepository.findByNutzerID1(id);
        for (Match match : matches) {
            if (match.getNutzerID2() == -1) {
                return true;
            }
        }
        return false;
    }
}

