package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/icebreaker_frage")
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
    public void getAllIceBreakers(@RequestBody int id) {
        service.getAnswers(id);
    }

}