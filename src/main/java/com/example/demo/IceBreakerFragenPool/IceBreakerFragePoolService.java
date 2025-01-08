package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.stereotype.Service;

@Service
public class IceBreakerFragePoolService {


    private final IceBreakerFragePoolRepository repository;

    public IceBreakerFragePoolService(IceBreakerFragePoolRepository repository) {
        this.repository = repository;
    }


    public void addNewIceBreakereFrage(IceBreakerFragePool frage) {
        repository.save(frage);
    }

    public String getIceBreakerFrageFromPool() {
        int randomId = (int) (Math.random() * repository.findMaxId()) + 1;
        IceBreakerFragePool iceBreakerFrage = repository.findById(randomId).orElse(null);

        if (iceBreakerFrage != null) {
            return iceBreakerFrage.getFrage();
        } else {
            return "Keine Frage gefunden";
        }
    }

    public void deleteIceBreakerFrage(int id) {
        repository.deleteById(id);
    }
}
