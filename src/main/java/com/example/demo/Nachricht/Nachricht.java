package com.example.demo.Nachricht;

//Autor: Philip Neugebauer

import com.example.demo.Chat.Chat;
import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Time;

@Entity
@Table(name = "nachrichten")
public class Nachricht {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nachrichtID;

    private Date datum;
    private Time zeitstempel;
    private int senderID;

    @ManyToOne
    @JoinColumn(name = "chatID_fk")
    private Chat chat;

    @OneToOne(cascade = CascadeType.REMOVE)
    private ChatNachricht chatnachricht;

    @OneToOne(cascade = CascadeType.REMOVE)
    private IceBreakerFrage icebreaker;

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

    public int getSender() {
        return senderID;
    }

    public void setSender(int sender) {
        this.senderID = sender;
    }

    public Chat getChat() {
        return chat;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    public IceBreakerFrage getIcebreaker() {
        return icebreaker;
    }

    public ChatNachricht getChatnachricht() {
        return chatnachricht;
    }

    public void setChatnachricht(ChatNachricht chatnachricht) {
        this.chatnachricht = chatnachricht;
    }

    public void setIcebreaker(IceBreakerFrage icebreaker) {
        this.icebreaker = icebreaker;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Zeitstempel: %s \n" +
                "Datum: %s \n" +
                "Sender: %s \n" +
                "com.example.demo.Chat: %s", nachrichtID, zeitstempel, datum, senderID, chat);
    }

    public String show() {
        if (chatnachricht != null) {
            return chatnachricht.showInChat();
        } else if (icebreaker != null) {
            return icebreaker.showInChat();
        }
        return "hier ist irgendwas falsch gelaufen";
    }

    public static Nachricht chatnachrichten(Time zeitstempel, Date datum, int sender, Chat chat, ChatNachricht chatnachricht, IceBreakerFrage icebreaker) {
        Nachricht chatnachrichten = new Nachricht();
        chatnachrichten.setZeitstempel(zeitstempel);
        chatnachrichten.setDatum(datum);
        chatnachrichten.setSender(sender);
        chatnachrichten.setChat(chat);
        chatnachrichten.setChatnachricht(chatnachricht);
        chatnachrichten.setIcebreaker(icebreaker);
        return chatnachrichten;
    }

}
