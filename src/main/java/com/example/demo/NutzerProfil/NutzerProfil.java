package com.example.demo.NutzerProfil;

//Autor: Philip Neugebauer

import com.example.demo.LogIn.Login;
import jakarta.persistence.*;

@Entity
@Table(name = "nutzerProfil")
public class NutzerProfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nutzerID;

    private String vorname;
    private String name;
    private int nutzerAlter;
    private String geschlecht;
    private String wohnort;

    @OneToOne
    @JoinColumn(name = "eMail_fk")
    private Login eMail;

    public NutzerProfil() {}

    public int getNutzerID() {
        return nutzerID;
    }

    public String getVorname() {
        return vorname;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNutzerAlter() {
        return nutzerAlter;
    }

    public void setNutzerAlter(int alter) {
        this.nutzerAlter = alter;
    }

    public String getGeschlecht() {
        return geschlecht;
    }

    public void setGeschlecht(String geschlecht) {
        this.geschlecht = geschlecht;
    }

    public String getWohnort() {
        return wohnort;
    }

    public void setWohnort(String wohnort) {
        this.wohnort = wohnort;
    }

    public Login geteMail() {
        return eMail;
    }

    public void seteMail(Login eMail) {
        this.eMail = eMail;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Vorname: %s \n" +
                "Name: %s \n" +
                "Alter: %s \n" +
                "Geschlecht: %s \n" +
                "Wohnort: %s \n" +
                "eMail: %s \n ", nutzerID, vorname, name, nutzerAlter, geschlecht, wohnort, eMail);
    }

    public static NutzerProfil nutzerProfil(String vorname, String name, int alter, String geschlecht, String wohnort, Login eMail) {
        NutzerProfil nutzerProfil = new NutzerProfil();
        nutzerProfil.setVorname(vorname);
        nutzerProfil.setName(name);
        nutzerProfil.setNutzerAlter(alter);
        nutzerProfil.setGeschlecht(geschlecht);
        nutzerProfil.setWohnort(wohnort);
        nutzerProfil.seteMail(eMail);
        return nutzerProfil;
    }

}
