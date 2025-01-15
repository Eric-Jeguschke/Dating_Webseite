package com.example.demo.LogIn;

//Autor: Philip Neugebauer

import com.example.demo.Security.SecurityConfig;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Entity
@Table(name = "login_Daten")
public class LogIn {

    @Id
    private String email;

    private String passwort;

    private String role; // Für die Datenbank

    public LogIn() {}

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswort() {
        return passwort;
    }

    public void setEmail(String eMail) {
        this.email = eMail;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    @Override
    public String toString() {
        return String.format("ID: %s \n" +
                "Passwort: %s", email, passwort);
    }

    public static LogIn logInDaten(String email, String passwort) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        LogIn logInDaten = new LogIn();
        logInDaten.setEmail(email);
        logInDaten.setRole("USER");
        logInDaten.setPasswort(passwordEncoder.encode(passwort));
        return logInDaten;
    }

    public static LogIn logIn(String email, String passwort, String role) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        LogIn logInDaten = new LogIn();
        logInDaten.setEmail(email);
        logInDaten.setPasswort(passwordEncoder.encode(passwort));
        logInDaten.setRole(role);
        return logInDaten;
    }
}
