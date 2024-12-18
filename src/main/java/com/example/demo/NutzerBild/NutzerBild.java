package com.example.demo.NutzerBild;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import jakarta.persistence.*;

@Entity
@Table(name = "com.example.demo.NutzerBild")
public class NutzerBild {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bildID;

    private int bild;

    @OneToOne
    @JoinColumn(name = "nutzer_fk")
    private NutzerProfil nutzer;

    public NutzerBild() {}

    public int getBild() {
        return bild;
    }

    public void setBild(int bild) {
        this.bild = bild;
    }

    public NutzerProfil getNutzer() {
        return nutzer;
    }

    public void setNutzer(NutzerProfil nutzer) {
        this.nutzer = nutzer;
    }

    @Override
    public String toString() {
        return String.format("bildID: %d \n" +
                "Bild: %d \n" +
                "Nutzer: %s", bildID, bild, nutzer);
    }

    public static NutzerBild nutzerBild(int bild, NutzerProfil nutzer) {
        NutzerBild nutzerBild = new NutzerBild();
        nutzerBild.setBild(bild);
        nutzerBild.setNutzer(nutzer);
        return nutzerBild;
    }
}
