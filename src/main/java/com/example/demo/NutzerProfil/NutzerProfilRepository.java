package com.example.demo.NutzerProfil;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerProfilRepository extends CrudRepository<NutzerProfil, Integer> {

}
