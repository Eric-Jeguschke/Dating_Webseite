package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.stereotype.Service;

@Service
public class IceBreakerFragePoolService {


    private final IceBreakerFragePoolRepository repository;

    public IceBreakerFragePoolService(IceBreakerFragePoolRepository repository) {
        this.repository = repository;
    }


    public void addNewIceBreakerFrage(IceBreakerFragePool frage) {
        repository.save(frage);
    }

    public void deleteIceBreakerFrage(int id) {
        repository.deleteById(id);
    }
}
