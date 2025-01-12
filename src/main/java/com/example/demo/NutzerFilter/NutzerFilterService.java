package com.example.demo.NutzerFilter;

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NutzerFilterService {

    private final NutzerFilterRepository repository;


    public NutzerFilterService(NutzerFilterRepository repo) {
        this.repository = repo;
    }

    public void saveFilter(String beziehungstyp, String geschlecht, String wohnort, int alterVon, int alterBis) {
        NutzerFilter filter = new NutzerFilter();
        filter.setBeziehungstyp(beziehungstyp);
        filter.setGeschlecht(geschlecht);
        filter.setWohnort(wohnort);
        filter.setAlterVon(alterVon);
        filter.setAlterBis(alterBis);

        repository.save(filter);
    }


}
