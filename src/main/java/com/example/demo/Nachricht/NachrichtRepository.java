package com.example.demo.Nachricht;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NachrichtRepository extends CrudRepository<Nachricht, String> {
}
