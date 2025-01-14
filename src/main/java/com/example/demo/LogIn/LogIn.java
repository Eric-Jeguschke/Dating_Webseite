package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "login_Daten")
public class LogIn {

    @Id
    private String eMail;

    private String passwort;

    private String role; // Für die Datenbank

    public LogIn() {}

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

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

    public static LogIn logInDaten(String eMail, String passwort) {
        LogIn logInDaten = new LogIn();
        logInDaten.seteMail(eMail);
        logInDaten.setRole("USER");
        logInDaten.setPasswort(passwort);
        return logInDaten;
    }

    public static LogIn logIn(String eMail, String passwort, String role) {
        LogIn logInDaten = new LogIn();
        logInDaten.seteMail(eMail);
        logInDaten.setPasswort(passwort);
        logInDaten.setRole(role);
        return logInDaten;
    }
}
