package com.example.demo.IceBreakerFrage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IceBreakerFrageController {

    @GetMapping("/icebreaker_frage")
    public String getIceBreaker_Frage() {
        return "IceBreaker_Frage";
    }
}