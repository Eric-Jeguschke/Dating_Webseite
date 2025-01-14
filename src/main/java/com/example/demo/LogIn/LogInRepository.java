package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogInRepository extends CrudRepository<LogIn, String> {
    //Optional<LoginDaten> findByEMail(String eMail);
}
