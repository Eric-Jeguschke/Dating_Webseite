package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import jakarta.persistence.*;

@Entity
@Table(name = "icebreaker_fragePool")
public class IceBreakerFragePool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFragePoolID;

    private String frage;

    public IceBreakerFragePool() {

    }

    public IceBreakerFragePool(String frage) {
        this.frage = frage;
    }


    public long getIceBreakerFragePoolID() {
        return iceBreakerFragePoolID;
    }

    public void setIceBreakerFragePoolID(int iceBreakerFragePoolID) {
        this.iceBreakerFragePoolID = iceBreakerFragePoolID;
    }

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    @Override
    public String toString() {
        return "IceBreakerFragenPool{" +
                "iceBreakerFragenPoolID=" + iceBreakerFragePoolID +
                ", frage='" + frage + '\'' +
                '}';
    }
}

