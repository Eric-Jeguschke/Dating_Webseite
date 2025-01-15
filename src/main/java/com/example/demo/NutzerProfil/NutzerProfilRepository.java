package com.example.demo.NutzerProfil;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutzerProfilRepository extends CrudRepository<NutzerProfil, Integer> {


    Optional<NutzerProfil> findByeMail_Email(String eMail);

}
