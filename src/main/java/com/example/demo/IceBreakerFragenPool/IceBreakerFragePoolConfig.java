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

            repository.saveAll(List.of(
                    new IceBreakerFragePool("Der, der oder der Nutella?"),
                    new IceBreakerFragePool("Der, die oder das Nutella?")
            ));
        };
    }
}
