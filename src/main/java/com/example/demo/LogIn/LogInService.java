package com.example.demo.LogIn;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LogInService {

    @Autowired
    private LogInRepository repository; // Repository für die Datenbankinteraktion

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); // Passwort-Encoder

    public boolean register(LogIn user) {

        if (repository.existsById(user.geteMail())) {
            return false;
        }
        user.setPasswort(passwordEncoder.encode(user.getPasswort()));

        repository.save(user);
        return true;
    }

    public boolean login(String eMail, String passwort) {
        LogIn user = repository.findById(eMail).orElse(null);
        if (user == null) {
            return false;
        }

        return passwordEncoder.matches(passwort, user.getPasswort());
    }

}


