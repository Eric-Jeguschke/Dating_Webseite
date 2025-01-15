package com.example.demo.NutzerBild;

import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/upload")
public class NutzerBildController {

    @Autowired
    private NutzerBildRepository nutzerBildRepository;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @PostMapping("/nutzerBild")
    public ResponseEntity<String> uploadBild(@RequestParam("file") MultipartFile file, @RequestParam int NutzerID) {
        try {
            System.out.println("Bild Angekommen");
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Kein Bild hochgeladen.");
            }
            byte[] bildBytes = file.getBytes();
            NutzerProfil profil = nutzerProfilRepository.findById(NutzerID)
                    .orElseThrow(() -> new RuntimeException("Nutzer nicht gefunden."));
            System.out.println(profil);
            NutzerBild bild = NutzerBild.nutzerBild(bildBytes, profil);
            nutzerBildRepository.save(bild);
            System.out.println("Bild saved");

            return ResponseEntity.ok("Bild erfolgreich hochgeladen und gespeichert.");
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Fehler beim Hochladen des Bildes.");
        }
    }
}
