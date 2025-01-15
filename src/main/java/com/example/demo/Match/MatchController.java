package com.example.demo.Match;

import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import com.example.demo.NutzerProfil.NutzerProfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/match")
public class MatchController {

    @Autowired
    private MatchService matchService;
    @Autowired
    private NutzerProfilService nutzerProfilService;

    @PostMapping("/find")
    public ResponseEntity<String> findMatch(@RequestBody NutzerFilter sucher) {
        try {
            System.out.println("Angekommen");
            matchService.nutzerFilterSpeichern(sucher);
            System.out.println("Filter gespeichert");

            System.out.println(!nutzerProfilService.hasChat(sucher.getNutzer().getNutzerID()));
            System.out.println(!nutzerProfilService.isInQueue(sucher.getNutzer().getNutzerID()));
            if (!nutzerProfilService.hasChat(sucher.getNutzer().getNutzerID()) &&
                    !nutzerProfilService.isInQueue(sucher.getNutzer().getNutzerID())) {
                System.out.println("hat keinen Chat");
                Boolean matchGefunden = matchService.findMatch(sucher);
                if (matchGefunden) {
                    return ResponseEntity.ok("Ein Match wurde gefunden und gespeichert.");
                } else {
                    return ResponseEntity.ok("Kein passendes Match gefunden. Ein Platzhalter wurde erstellt.");
                }
            }
            return ResponseEntity.ok("Du hast schon ein Match gestartet.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Fehler bei der Match-Suche: " + e.getMessage());
        }
    }
}
