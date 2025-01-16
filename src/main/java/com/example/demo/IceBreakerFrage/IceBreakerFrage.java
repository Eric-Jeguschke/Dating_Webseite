package com.example.demo.IceBreakerFrage;

//Autor: Philip Neugebauer

import com.example.demo.Nachricht.Nachricht;
import jakarta.persistence.*;

@Entity
@Table(name = "iceBreakerFrage")
public class IceBreakerFrage {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFrageID;

    private String frage = "";
    private String antwort = "";
    private String antwort2 = "";

    public IceBreakerFrage () {}

    public int getIceBreakerFrageID() {
        return iceBreakerFrageID;
    }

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

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Frage: %s \n" +
                "Antwort: %s \n" +
                "Antwort2: %s \n", iceBreakerFrageID, frage, antwort, antwort2);
    }

    public String showInChat() {
        return String.format("%s \n" +
                "Antwort 1: %s \n" +
                "Antwort 2: %s \n", frage, antwort, antwort2);
    }

    public static IceBreakerFrage iceBreakerFrage(String frage, String antwort, String antwort2) {
        IceBreakerFrage iceBreakerFrage = new IceBreakerFrage();
        iceBreakerFrage.setFrage(frage);
        iceBreakerFrage.setAntwort(antwort);
        iceBreakerFrage.setAntwort2(antwort2);
        return iceBreakerFrage;
    }
}
