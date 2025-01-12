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
                    IceBreakerFragePool.iceBreakerFragePool("Der, der oder der Nutella?"),
                    IceBreakerFragePool.iceBreakerFragePool("Der, die oder das Nutella?")
            ));
        };
    }
}
