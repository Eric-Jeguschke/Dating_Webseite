package com.example.demo.Match;

import com.example.demo.NutzerFilter.NutzerFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/match")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @PostMapping("/find")
    public ResponseEntity<String> findMatch(@RequestBody NutzerFilter sucher) {
        try {
            System.out.println("Angekommen");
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
