package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import jakarta.persistence.*;

@Entity
@Table(name = "iceBreakerFragePool")
public class IceBreakerFragePool {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFragePoolID;

    private String frage;

    public IceBreakerFragePool() {

    }

    public long getIceBreakerFragePoolID() {
        return iceBreakerFragePoolID;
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

    public static IceBreakerFragePool iceBreakerFragePool(String frage) {
        IceBreakerFragePool iceBreakerFragePool = new IceBreakerFragePool();
        iceBreakerFragePool.setFrage(frage);
        return iceBreakerFragePool;
    }
}

