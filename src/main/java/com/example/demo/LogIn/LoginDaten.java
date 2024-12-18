package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Login_Daten")
public class LoginDaten {

    @Id
    private String eMail;

    private String passwort;

    public LoginDaten() {}

    public String geteMail() {
        return eMail;
    }

    public String getPasswort() {
        return passwort;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    @Override
    public String toString() {
        return String.format("ID: %s \n" +
                "Passwort: %s", eMail, passwort);
    }

    public static LoginDaten loginDaten(String eMail, String passwort) {
        LoginDaten loginDaten = new LoginDaten();
        loginDaten.seteMail(eMail);
        loginDaten.setPasswort(passwort);
        return loginDaten;
    }
}
