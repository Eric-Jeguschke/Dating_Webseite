package com.example.demo.ChatNachricht;

//Autor: Philip Neugebauer

import com.example.demo.Chat.Chat;
import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "ChatNachrichten")
public class ChatNachricht {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nachrichtID;

    private Date zeitstempel;
    private String nachricht;
    private String sender;

    @ManyToOne
    @JoinColumn(name = "chatID_fk")
    private Chat chat;

    public ChatNachricht() {}

    public ChatNachricht(Date zeitstempel, String nachricht, String sender, Chat chat) {

    }

    public Date getZeitstempel() {
        return zeitstempel;
    }

    public void setZeitstempel(Date zeitstempel) {
        this.zeitstempel = zeitstempel;
    }

    public String getNachricht() {
        return nachricht;
    }

    public void setNachricht(String nachricht) {
        this.nachricht = nachricht;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public Chat getChat() {
        return chat;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Zeitstempel: %s \n" +
                "Nachricht: %s \n" +
                "Sender: %s \n" +
                "com.example.demo.Chat: %s", nachrichtID, zeitstempel, nachricht, sender, chat);
    }

    public static ChatNachricht chatnachrichten(Date zeitstempel, String nachricht, String sender, Chat chat) {
        ChatNachricht chatnachrichten = new ChatNachricht();
        chatnachrichten.setZeitstempel(zeitstempel);
        chatnachrichten.setNachricht(nachricht);
        chatnachrichten.setSender(sender);
        chatnachrichten.setChat(chat);
        return chatnachrichten;
    }

}
