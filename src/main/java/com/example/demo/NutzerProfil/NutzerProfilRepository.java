package com.example.demo.NutzerProfil;

//Autor: Philip Neugebauer

import com.example.demo.LogIn.LogIn;
import com.example.demo.LogIn.LogInRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutzerProfilRepository extends CrudRepository<NutzerProfil, Integer> {


    Optional<NutzerProfil> findByeMail_Email(String eMail);

}
