package com.example.demo.ChatNachricht;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatNachrichtRepository extends CrudRepository<ChatNachricht, String> {
}
