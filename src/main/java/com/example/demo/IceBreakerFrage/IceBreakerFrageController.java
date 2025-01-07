package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(path = "IceBreakerFrage")
public class IceBreakerFrageController {

    IceBreakerFrageService service;

    @Autowired
    public IceBreakerFrageController(IceBreakerFrageService service) {
        this.service = service;
    }


    @GetMapping("/icebreaker_frage")
    public String createNewIceBreaker() {
        return service.getNewIceBreakerFrage();
    }

    @PostMapping
    public void getAllIceBreakers(@RequestBody int id) {
        service.getAnswers(id);
    }

}