package com.example.demo.Match;

//Autor: Philip Neugebauer

import com.example.demo.Chat.Chat;
import com.example.demo.NutzerProfil.NutzerProfil;
import jakarta.persistence.*;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int matchID;

    private int nutzerID1;
    private int nutzerID2;
    private int bildenthüllungsStatus;

    @OneToOne
    @JoinColumn(name = "chat_fk")
    private Chat chat;

    @OneToOne
    @JoinColumn(name = "nutzer_fk")
    private NutzerProfil nutzer;

    public Match() {}

    public int getNutzerID1() {
        return nutzerID1;
    }

    public void setNutzerID1(int nutzerID1) {
        this.nutzerID1 = nutzerID1;
    }

    public int getNutzerID2() {
        return nutzerID2;
    }

    public void setNutzerID2(int nutzerID2) {
        this.nutzerID2 = nutzerID2;
    }

    public int getBildenthüllungsStatus() {
        return bildenthüllungsStatus;
    }

    public void setBildenthüllungsStatus(int bildenthüllungsStatus) {
        this.bildenthüllungsStatus = bildenthüllungsStatus;
    }

    public Chat getChat() {
        return chat;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    public NutzerProfil getNutzer() {
        return nutzer;
    }

    public void setNutzer(NutzerProfil nutzer) {
        this.nutzer = nutzer;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "NutzerID1: %s \n" +
                "NutzerID2: %s \n" +
                "Bildenthüllungsstatus: %s \n" +
                "com.example.demo.NutzerProfil: %s \n" +
                "Nutzer: %s", matchID, nutzerID1, nutzerID2, bildenthüllungsStatus, chat, nutzer);
    }

    public static Match match(int nutzerID1, int nutzerID2, int bildenthüllungsStatus, Chat chat, NutzerProfil nutzer) {
        Match match = new Match();
        match.setNutzerID1(nutzerID1);
        match.setNutzerID2(nutzerID2);
        match.setBildenthüllungsStatus(bildenthüllungsStatus);
        match.setChat(chat);
        match.setNutzer(nutzer);
        return match;
    }
}
