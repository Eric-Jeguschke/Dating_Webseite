package com.example.demo.LogIn;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.Objects;
import java.util.Optional;


// von Eric Jeguschke

@Service
public class LogInService {

    @Autowired
    private LogInRepository repository; // Repository für die Datenbankinteraktion

    public boolean register(String eMail,String password,String password2, Model model) {

        if (repository.existsById(eMail)) {
            model.addAttribute("error", "E-Mail bereits registriert!");
            return false;
        } else if(!password.equals(password2)){
            model.addAttribute("error", "Die Passwörter sind nicht gleich!");
            return false;
        }
        LogIn logIn = LogIn.logInDaten(eMail, password);
        repository.save(logIn);
        model.addAttribute("success", "Jetzt wird es Zeit deine IceBreaker-Karriere anzufangen!");
        return true;
    }


}


