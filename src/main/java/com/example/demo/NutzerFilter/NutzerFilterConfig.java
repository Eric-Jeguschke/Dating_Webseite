package com.example.demo.NutzerFilter;

import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.IceBreakerFrage.IceBreakerFrageRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.util.List;

public class NutzerFilterConfig {

    @Bean
    CommandLineRunner commandLineRunner(NutzerFilterRepository repository) {
        return args -> {
            //NutzerFilter erste = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 22);
            //NutzerFilter zweite = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 22);

            //repository.saveAll(List.of(erste, zweite));
        };
    }
}
