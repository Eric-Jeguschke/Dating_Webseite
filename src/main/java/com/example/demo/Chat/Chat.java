package com.example.demo.Chat;

//Autor: Philip Neugebauer

import jakarta.persistence.*;

@Entity
@Table(name = "chat")
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int chatID;

    public Chat() {}

    public int getChatID() {
        return chatID;
    }

    @Override
    public String toString() {
        return String.format("%d", chatID);
    }

    public static Chat chat() {
        return new Chat();
    }
}