package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@Controller
@RequestMapping("/iceBreakerFrage")
public class IceBreakerFrageController {

    IceBreakerFrageService service;

    @Autowired
    public IceBreakerFrageController(IceBreakerFrageService service) {
        this.service = service;
    }


    @GetMapping("/new")
    public String createNewIceBreaker(Model model) {
        model.addAttribute("iceBreakerFrage", service.getNewIceBreakerFrage());
        return "IceBreakerFrage";
    }

    @PostMapping("/get")
    public void getIceBreakerAnswers(@RequestBody int id) {
        service.getAnswers(id);
    }

    @PostMapping("/save")
    public String saveIceBreakerAnswer(@RequestParam String antwort) {
        // Hier kannst du die Antwort speichern oder weiterverarbeiten
        System.out.println("Erhaltene Antwort: " + antwort);
        return "Antwort erfolgreich gespeichert";
    }

}