package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginDatenRepository extends CrudRepository<LoginDaten, String> {
    //Optional<LoginDaten> findByEMail(String eMail);
}
