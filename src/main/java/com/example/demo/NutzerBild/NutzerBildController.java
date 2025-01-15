package com.example.demo.NutzerBild;

import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller("/upload")
public class NutzerBildController {

    @Autowired
    private NutzerBildRepository nutzerBildRepository;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @PostMapping("/nutzerBild")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file,@RequestParam int NutzerID) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Kein Bild hochgeladen.");
            }
            byte[] bildBytes = file.getBytes();
            NutzerBild.nutzerBild(bildBytes, nutzerProfilRepository.findById(NutzerID).get());

            return ResponseEntity.ok("Bild erfolgreich hochgeladen und gespeichert.");
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Fehler beim Hochladen des Bildes.");
        }
    }
}
