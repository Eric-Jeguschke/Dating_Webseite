package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.NutzerBild.NutzerBild;
import com.example.demo.NutzerBild.NutzerBildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class NutzerProfilService {

    private final NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private NutzerBildRepository nutzerBildRepository;

    public NutzerProfilService(NutzerProfilRepository repository) {
        this.nutzerProfilRepository = repository;
    }

    public void saveProfil(String vorname, String nachName, int alter, String geschlecht, String wohnort, LogIn eMail, MultipartFile file){
        NutzerProfil profil = NutzerProfil.nutzerProfil(
                vorname,
                nachName,
                alter,
                geschlecht,
                wohnort,
                eMail);
        nutzerProfilRepository.save(profil);
        System.out.println("Profil saved");
        try {
            byte[] bildBytes = file.getBytes();
            NutzerBild bild = NutzerBild.nutzerBild(bildBytes, profil);
            nutzerBildRepository.save(bild);
            System.out.println("Bild saved");
        } catch (IOException e) {
            e.printStackTrace();
        }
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

