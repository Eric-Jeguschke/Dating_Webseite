package com.example.demo.NutzerFilter;

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import com.example.demo.NutzerProfil.NutzerProfil;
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
    public NutzerFilterController(NutzerFilterService serv) {
        this.service = serv;
    }

    @PostMapping("/save")
    public String saveFilter(
            @RequestParam(required = false) String beziehungstyp,
            @RequestParam(required = false) String geschlecht,
            @RequestParam(required = false) String wohnort,
            @RequestParam(required = false) Integer alterVon,
            @RequestParam(required = false) Integer alterBis,
            Model model)
    {

        if (beziehungstyp == null || geschlecht == null || wohnort == null || alterVon == null || alterBis == null) {
            model.addAttribute("Fehler", "Bitte füllen Sie alle Felder aus!");
            return "home";
        }
        service.saveFilter(beziehungstyp, geschlecht, wohnort, alterVon, alterBis, new NutzerProfil());

        return "redirect:/iceBreakerFrage/new";
    }


}
