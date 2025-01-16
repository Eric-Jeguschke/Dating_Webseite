package com.example.demo.NutzerProfil;

import com.example.demo.Chat.Chat;
import com.example.demo.IceBreakerFrage.IceBreakerFrageService;
import com.example.demo.LogIn.LogIn;
import com.example.demo.Match.Match;
import com.example.demo.NutzerBild.NutzerBild;
import com.example.demo.NutzerBild.NutzerBildRepository;
import com.example.demo.NutzerFilter.NutzerFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// von Eric Jeguschke und Philip Neugebauer

@CrossOrigin
@Controller
public class NutzerProfilController {

    @Autowired
    private NutzerProfilService service;

    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;
    @Autowired
    private IceBreakerFrageService iceBreakerFrageService;


    @PostMapping("/profilSave")
    public String saveProfil(
            @RequestParam String vorname,
            @RequestParam String nachname,
            @RequestParam int alter,
            @RequestParam String geschlecht,
            @RequestParam String wohnort,
            @RequestParam MultipartFile file) {
        service.saveProfil(vorname, nachname, alter, geschlecht, wohnort, file);
        return "redirect:/home";
    }

    @PostMapping("/hasChat")
    public boolean hasChat(@RequestBody NutzerProfil nutzerProfil) {
        return service.hasChat(nutzerProfil.getNutzerID());
    }

    @GetMapping("/hasChatSessionNew")
    public ResponseEntity<Boolean> hasChatSessionNew() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        boolean status = service.hasChat(nutzerProfil.getNutzerID());
        boolean chatNewIceBreakerStatus = iceBreakerFrageService.chatNewIceBreakerService(nutzerProfil.getNutzerID(), status);
        return ResponseEntity.ok(chatNewIceBreakerStatus);
    }

    @GetMapping("/profil")
    public String showProfil(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();

        NutzerProfil nutzerProfil = nutzerProfilRepository.findByeMail_Email(userEmail).orElse(null);
        if (nutzerProfil != null) {
            model.addAttribute("nutzerProfil", nutzerProfil);
        } else {
            NutzerProfil newNutzerProfil = NutzerProfil.nutzerProfil("", "", 0, "", "", null);
            model.addAttribute("nutzerProfil", newNutzerProfil);
        }
        return "Profil";
    }

    @GetMapping("/getBild")
    public ResponseEntity<byte[]> getBild() {
        System.out.println("Ich wurde auf den Profil geklickt!");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        if (service.getBild(userEmail).isPresent()) {
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(service.getBild(userEmail).get().getBild());
        } else {
            Path path = Paths.get("src/main/resources/static/images/Profil.png");
            try {
                return ResponseEntity.ok()
                        .contentType(MediaType.IMAGE_JPEG)
                        .body(Files.readAllBytes(path));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}