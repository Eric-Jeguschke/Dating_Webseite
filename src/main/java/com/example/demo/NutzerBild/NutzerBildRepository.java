package com.example.demo.NutzerBild;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutzerBildRepository extends CrudRepository<NutzerBild, Integer> {
    public Optional<NutzerBild> findByNutzer(NutzerProfil nutzer);
}
