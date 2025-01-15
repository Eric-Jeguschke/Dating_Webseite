package com.example.demo.NutzerFilter;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutzerFilterRepository extends CrudRepository<NutzerFilter, String> {

    Optional<NutzerFilter> findNutzerFilterByNutzer(NutzerProfil nutzer);

}
