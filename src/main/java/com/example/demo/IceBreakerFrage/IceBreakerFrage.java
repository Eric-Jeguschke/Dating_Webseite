package com.example.demo.IceBreakerFrage;

//Autor: Philip Neugebauer

import com.example.demo.ChatNachricht.ChatNachricht;
import jakarta.persistence.*;

@Entity
@Table(name = "icebreaker_frage")
public class IceBreakerFrage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFrageID;

    private String frage;
    private String antwort;

    //@ManyToOne
    //private ChatNachricht chatnachrichten;

    public IceBreakerFrage () {

    }

    public IceBreakerFrage(String frag, String antw) {
        this.frage = frag;
        this.antwort = antw;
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

  //  public ChatNachricht getChatnachrichten() {
  //      return chatnachrichten;
  //  }

  //  public void setChatnachrichten(ChatNachricht chatnachrichten) {
  //      this.chatnachrichten = chatnachrichten;
  //  }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Frage: %s \n" +
                "Antwort: %s \n" +
                "Chatnachricht: %s \n", iceBreakerFrageID, frage, antwort);
    }

    public static IceBreakerFrage iceBreakerFrage(String frage, String antwort) {
        IceBreakerFrage iceBreakerFrage = new IceBreakerFrage();
        iceBreakerFrage.setFrage(frage);
        iceBreakerFrage.setAntwort(antwort);
        return iceBreakerFrage;
    }
}
