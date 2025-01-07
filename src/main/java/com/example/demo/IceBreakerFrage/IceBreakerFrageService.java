package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class IceBreakerFrageService {

    private final IceBreakerFrageRepository repository;
    private final ApplicationContext context;
    // Kontext für Lazy Initialization

    private IceBreakerFragePoolService poolService;
    // PoolService wird erst bei Bedarf erstellt

    public IceBreakerFrageService(IceBreakerFrageRepository repository, ApplicationContext context) {
        this.repository = repository;
        this.context = context;
    }

    public String getNewIceBreakerFrage() {
        if (poolService == null) {
            poolService = context.getBean(IceBreakerFragePoolService.class);
        }
        return poolService.getIceBreakerFrageFromPool();
    }

    public String getAnswers(int id) {
        return "";
    }
}
