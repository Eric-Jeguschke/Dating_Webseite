package com.example.demo.NutzerBild;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import jakarta.persistence.*;

@Entity
@Table(name = "nutzerBild")
public class NutzerBild {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bildID;

    @Lob
    private byte[] bild;

    @OneToOne
    @JoinColumn(name = "nutzer_fk")
    private NutzerProfil nutzer;

    public NutzerBild() {}

    public void setBildID(int bildID) {
        this.bildID = bildID;
    }

    public int getBildID() {
        return bildID;
    }

    public byte[] getBild() {
        return bild;
    }

    public void setBild(byte[] bild) {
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

    public static NutzerBild nutzerBild(byte[] bild, NutzerProfil nutzer) {
        NutzerBild nutzerBild = new NutzerBild();
        nutzerBild.setBild(bild);
        nutzerBild.setNutzer(nutzer);
        return nutzerBild;
    }
}
