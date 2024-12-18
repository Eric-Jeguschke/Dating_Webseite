package com.example.demo.ChatNachricht;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatNachrichtRepository extends CrudRepository<ChatNachricht, String> {
}
