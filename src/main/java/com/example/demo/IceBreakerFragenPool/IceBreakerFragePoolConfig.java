package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class IceBreakerFragePoolConfig {

            @Bean(name = "IceBreakerFrage")
    CommandLineRunner commandLineRunner(IceBreakerFragePoolRepository repository) {
        return args -> {
            IceBreakerFragePool erste = new IceBreakerFragePool("Der, der oder der Nutella?");
            IceBreakerFragePool zweite = new IceBreakerFragePool("Der, die oder das Nutella?");

            repository.saveAll(List.of(erste, zweite));
        };
    }
}
