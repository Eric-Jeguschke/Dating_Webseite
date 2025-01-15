package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LogInRepository extends CrudRepository<LogIn, String> {

    Optional<LogIn> findByEmail(String email);
}
