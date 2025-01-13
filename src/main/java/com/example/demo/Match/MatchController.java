package com.example.demo.Match;

import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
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
    private NutzerFilterRepository nutzerFilterRepository;
    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @PostMapping("/find")
    public ResponseEntity<String> findMatch(@RequestBody NutzerFilter sucher) {
        try {
            NutzerProfil nutzerProfil = nutzerProfilRepository.findById(sucher.getNutzer().getNutzerID())
                    .orElseThrow(() -> new RuntimeException("NutzerProfil not found"));

            sucher.setNutzer(nutzerProfil);
            nutzerFilterRepository.save(sucher);
            //NutzerFilter filter = NutzerFilter.filter(sucher.getBeziehungstyp(), sucher.getGeschlecht(), sucher.getWohnort(), sucher.getAlterVon(), sucher.getAlterBis(), nutzerProfilRepository.findById(sucher.getNutzer().getNutzerID()).get());
            //nutzerFilterRepository.save(filter);
            System.out.println("Angekommen \n" + sucher);
            Boolean matchGefunden = matchService.findMatch(sucher);
            if (matchGefunden) {
                return ResponseEntity.ok("Ein Match wurde gefunden und gespeichert.");
            } else {
                return ResponseEntity.ok("Kein passendes Match gefunden. Ein Platzhalter wurde erstellt.");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Fehler bei der Match-Suche: " + e.getMessage());
        }
    }
}
