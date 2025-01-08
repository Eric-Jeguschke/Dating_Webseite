package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import jakarta.persistence.*;

@Entity
@Table(name = "icebreaker_fragePool")
public class IceBreakerFragePool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFragePollID;

    private String frage;

    public IceBreakerFragePool() {

    }

    public IceBreakerFragePool(String frage) {
        this.frage = frage;
    }


    public long getIceBreakerFragenPollID() {
        return iceBreakerFragePollID;
    }

    public void setIceBreakerFragenPollID(int iceBreakerFragenPollID) {
        this.iceBreakerFragePollID = iceBreakerFragenPollID;
    }

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    @Override
    public String toString() {
        return "IceBreakerFragenPoll{" +
                "iceBreakerFragenPollID=" + iceBreakerFragePollID +
                ", frage='" + frage + '\'' +
                '}';
    }
}

