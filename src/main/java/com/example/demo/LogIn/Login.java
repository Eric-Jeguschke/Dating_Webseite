package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "login_Daten")
public class Login {

    @Id
    private String eMail;

    private String passwort;

    public Login() {}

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

    public static Login loginDaten(String eMail, String passwort) {
        Login loginDaten = new Login();
        loginDaten.seteMail(eMail);
        loginDaten.setPasswort(passwort);
        return loginDaten;
    }
}
