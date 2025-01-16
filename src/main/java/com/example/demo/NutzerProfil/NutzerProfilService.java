package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.LogIn;
import com.example.demo.LogIn.LogInRepository;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.NutzerBild.NutzerBild;
import com.example.demo.NutzerBild.NutzerBildRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

// von Eric Jeguschke

@Service
public class NutzerProfilService {

    private final NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private LogInRepository logInRepository;

    @Autowired
    private NutzerBildRepository nutzerBildRepository;

    public NutzerProfilService(NutzerProfilRepository repository) {
        this.nutzerProfilRepository = repository;
    }

    public void saveProfil(String vorname, String nachName, int alter, String geschlecht, String wohnort, MultipartFile file){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        LogIn logIn = logInRepository.findByEmail(userEmail).orElseThrow();
        int nutzerID = -1;
        if (nutzerProfilRepository.findByeMail_Email(userEmail).isPresent()) {
            nutzerID = nutzerProfilRepository.findByeMail_Email(userEmail).get().getNutzerID();
        }
        NutzerProfil profil = NutzerProfil.nutzerProfil(
                vorname,
                nachName,
                alter,
                geschlecht,
                wohnort,
                logIn);
        if (nutzerID != -1) {
            profil.setNutzerID(nutzerID);
        }
        nutzerProfilRepository.save(profil);
        System.out.println("Profil saved");
        if (!file.isEmpty()) {
            try {
                byte[] bildBytes = file.getBytes();
                NutzerBild bild = NutzerBild.nutzerBild(bildBytes, profil);
                int bildID = -1;
                if (nutzerBildRepository.findByNutzer(profil).isPresent()) {
                    bildID = nutzerBildRepository.findByNutzer(profil).get().getBildID();
                }
                if (bildID != -1) {
                    bild.setBildID(bildID);
                }
                nutzerBildRepository.save(bild);
                System.out.println("Bild saved");
            } catch (IOException e) {
                e.printStackTrace();
            }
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

    public Optional<NutzerBild> getBild(String userEmail) {
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).get();
        return nutzerBildRepository.findByNutzer(nutzerProfil);
    }
}

