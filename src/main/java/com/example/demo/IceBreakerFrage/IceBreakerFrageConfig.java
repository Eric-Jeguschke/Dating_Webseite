package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class IceBreakerFrageConfig {

    @Bean
    CommandLineRunner commandLineRunner(IceBreakerFrageRepository repository) {
        return args -> {
            IceBreakerFrage erste = new IceBreakerFrage("Der, der oder der Nutella?", "Das");
            IceBreakerFrage zweite = new IceBreakerFrage("Der, die oder das Nutella?", "Der");

            repository.saveAll(List.of(erste, zweite));
        };
    }
}