package com.example.demo.NutzerFilter;

import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolService;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// von Eric Jeguschke und Philip Neugebauer

@Service
public class NutzerFilterService {

    private final NutzerFilterRepository repository;


    public NutzerFilterService(NutzerFilterRepository repo) {
        this.repository = repo;
    }

    public void saveFilter(String beziehungstyp, String geschlecht, String wohnort, int alterVon, int alterBis, NutzerProfil nutzer) {
        NutzerFilter filter = NutzerFilter.filter(beziehungstyp, geschlecht, wohnort, alterVon, alterBis, nutzer);
        repository.save(filter);
    }


}
