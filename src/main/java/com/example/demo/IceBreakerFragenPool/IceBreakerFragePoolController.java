package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@Controller
@RequestMapping("/iceBreakerFragePool")
public class IceBreakerFragePoolController {

    private final IceBreakerFragePoolService service;

    @Autowired
    public IceBreakerFragePoolController(IceBreakerFragePoolService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public void addNewIceBreakerFrage(@RequestBody IceBreakerFragePool frage) {
        service.addNewIceBreakerFrage(frage);
    }

    @DeleteMapping(path = "/{iceBreakerFragePoolID}")
    public void deleteIceBreakerFrage(@PathVariable int id) {
        service.deleteIceBreakerFrage(id);
    }
}
