package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class IceBreakerFrageService {

    private final IceBreakerFrageRepository repository;
    private final ApplicationContext context;
    // Context für Lazy Initialization

    private IceBreakerFragePoolRepository poolRepository;
    // PoolService wird erst bei Bedarf erstellt

    public IceBreakerFrageService(IceBreakerFrageRepository repository, ApplicationContext context) {
        this.repository = repository;
        this.context = context;
    }

    public String getNewIceBreakerFrage() {
        poolRepository = context.getBean(IceBreakerFragePoolRepository.class);
        int randomId = (int) (Math.random() * poolRepository.findMaxId()) + 1;
        IceBreakerFragePool iceBreakerFrage = poolRepository.findById(randomId).orElse(null);

        if (iceBreakerFrage != null) {
            return iceBreakerFrage.getFrage();
        } else {
            return "Keine Frage gefunden";
        }
    }

    public String getAnswers(int id) {
        return "";
    }
}
