package com.example.demo.NutzerProfil;

//Autor: Philip Neugebauer

import com.example.demo.LogIn.Login;
import jakarta.persistence.*;

@Entity
@Table(name = "nutzer_profil")
public class NutzerProfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nutzerID;

    private String vorname;
    private String name;
    private int alterNutzer;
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

    public int getAlterNutzer() {
        return alterNutzer;
    }

    public void setAlterNutzer(int alter) {
        this.alterNutzer = alter;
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
                "eMail: %s \n ", nutzerID, vorname, name, alterNutzer, geschlecht, wohnort, eMail);
    }

    public static NutzerProfil nutzerProfil(String vorname, String name, int alter, String geschlecht, String wohnort, Login eMail) {
        NutzerProfil nutzerProfil = new NutzerProfil();
        nutzerProfil.setVorname(vorname);
        nutzerProfil.setName(name);
        nutzerProfil.setAlterNutzer(alter);
        nutzerProfil.setGeschlecht(geschlecht);
        nutzerProfil.setWohnort(wohnort);
        nutzerProfil.seteMail(eMail);
        return nutzerProfil;
    }

}
