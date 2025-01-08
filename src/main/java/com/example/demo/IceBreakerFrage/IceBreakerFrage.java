package com.example.demo.IceBreakerFrage;

//Autor: Philip Neugebauer

import com.example.demo.Nachricht.Nachricht;
import jakarta.persistence.*;

@Entity
@Table(name = "IceBreakerFrage")
public class IceBreakerFrage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFrageID;

    private String frage;
    private String antwort;
    private String antwort2;

    @OneToOne
    private Nachricht chatnachrichten;

    public IceBreakerFrage() {}

    public String getAntwort2() {
        return antwort2;
    }

    public void setAntwort2(String antwort2) {
        this.antwort2 = antwort2;
    }

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    public String getAntwort() {
        return antwort;
    }

    public void setAntwort(String antwort) {
        this.antwort = antwort;
    }

    public Nachricht getChatnachrichten() {
        return chatnachrichten;
    }

    public void setChatnachrichten(Nachricht chatnachrichten) {
        this.chatnachrichten = chatnachrichten;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Frage: %s \n" +
                "Antwort: %s \n" +
                "Antwort2: %s \n" +
                "Chatnachricht: %s \n", iceBreakerFrageID, frage, antwort, antwort2, chatnachrichten);
    }

    public static IceBreakerFrage iceBreakerFrage(String frage, String antwort, String antwort2, Nachricht chatnachrichten) {
        IceBreakerFrage iceBreakerFrage = new IceBreakerFrage();
        iceBreakerFrage.setFrage(frage);
        iceBreakerFrage.setAntwort(antwort);
        iceBreakerFrage.setAntwort2(antwort2);
        iceBreakerFrage.setChatnachrichten(chatnachrichten);
        return iceBreakerFrage;
    }
}
