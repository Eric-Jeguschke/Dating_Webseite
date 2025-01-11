package com.example.demo.Nachricht;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NachrichtRepository extends CrudRepository<Nachricht, String> {
    //List<Nachricht> findAllByChatId(int chatID);
}