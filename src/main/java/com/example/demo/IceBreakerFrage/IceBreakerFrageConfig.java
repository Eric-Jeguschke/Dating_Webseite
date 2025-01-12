package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class IceBreakerFrageConfig {

    @Bean
    CommandLineRunner commandLineRunner(IceBreakerFrageRepository repository) {
        return args -> {
            IceBreakerFrage erste = IceBreakerFrage.iceBreakerFrage("Der, der oder der Nutella?", "Das", "Der");
            IceBreakerFrage zweite = IceBreakerFrage.iceBreakerFrage("Der, die oder das Nutella?", "Der", "Das");

            repository.saveAll(List.of(erste, zweite));
        };
    }
}