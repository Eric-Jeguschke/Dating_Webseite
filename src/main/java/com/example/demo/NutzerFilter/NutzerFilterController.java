package com.example.demo.NutzerFilter;

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/nutzerFilter")
public class NutzerFilterController {

    private final NutzerFilterService service;
    @Autowired
    private NutzerProfilRepository nutzerProfilRepository;

    @Autowired
    public NutzerFilterController(NutzerFilterService serv) {
        this.service = serv;
    }

    @PostMapping("/save")
    public String saveFilter(
            @RequestParam String beziehungstyp,
            @RequestParam String geschlecht,
            @RequestParam String wohnort,
            @RequestParam Integer alterVon,
            @RequestParam Integer alterBis,
            Model model) {
        NutzerProfil nutzerProfil = new NutzerProfil();
        nutzerProfilRepository.save(nutzerProfil);
        service.saveFilter(beziehungstyp, geschlecht, wohnort, alterVon, alterBis, nutzerProfil);

        return "redirect:/iceBreakerFrage/new";

    }
}
