package com.example.demo.Nachricht;

//Autor: Philip Neugebauer und Paul Kretzschmar

import com.example.demo.Chat.Chat;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NachrichtRepository extends CrudRepository<Nachricht, String> {
    List<Nachricht> findAllByChat(Chat chat);
}