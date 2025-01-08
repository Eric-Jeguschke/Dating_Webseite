package com.example.demo.Nachricht;

//Autor: Philip Neugebauer

import com.example.demo.Chat.Chat;
import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Time;

@Entity
@Table(name = "Nachrichten")
public class Nachricht {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nachrichtID;

    private Date datum;
    private Time zeitstempel;
    private String sender;

    @ManyToOne
    @JoinColumn(name = "chatID_fk")
    private Chat chat;

    public Nachricht() {}

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public Time getZeitstempel() {
        return zeitstempel;
    }

    public void setZeitstempel(Time zeitstempel) {
        this.zeitstempel = zeitstempel;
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
                "Datum: %s \n" +
                "Sender: %s \n" +
                "com.example.demo.Chat: %s", nachrichtID, zeitstempel, datum, sender, chat);
    }

    public static Nachricht chatnachrichten(Time zeitstempel, Date datum, String sender, Chat chat) {
        Nachricht chatnachrichten = new Nachricht();
        chatnachrichten.setZeitstempel(zeitstempel);
        chatnachrichten.setDatum(datum);
        chatnachrichten.setSender(sender);
        chatnachrichten.setChat(chat);
        return chatnachrichten;
    }

}
