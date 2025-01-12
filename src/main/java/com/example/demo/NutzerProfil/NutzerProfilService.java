package com.example.demo.NutzerProfil;

import com.example.demo.LogIn.Login;
import org.springframework.stereotype.Service;

@Service
public class NutzerProfilService {

    private final NutzerProfilRepository repository;

    public NutzerProfilService(NutzerProfilRepository repository) {
        this.repository = repository;
    }

    public void saveProfil(String vorname, String nachName, int alter,String beziehungstyp, String geschlecht, String wohnort, Login eMail){
        NutzerProfil profil = NutzerProfil.nutzerProfil(
                vorname,
                nachName,
                alter,
                geschlecht,
                beziehungstyp,
                wohnort,
                eMail);
        repository.save(profil);
    }

}

