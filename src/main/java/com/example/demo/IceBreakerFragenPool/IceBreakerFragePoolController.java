package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/icebreaker_fragePool")
public class IceBreakerFragePoolController {

    private final IceBreakerFragePoolService service;

    @Autowired
    public IceBreakerFragePoolController(IceBreakerFragePoolService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public void addNewIceBreakereFrage(@RequestBody IceBreakerFragePool frage) {
        service.addNewIceBreakereFrage(frage);
    }

    @GetMapping("/get")
    public String getIceBreakerFrage() {
        return service.getIceBreakerFrageFromPool();
    }

    @DeleteMapping(path = "/{iceBreakerFragePoolID}")
    public void deleteIceBreakerFrage(@PathVariable int id) {
        service.deleteIceBreakerFrage(id);
    }
}
