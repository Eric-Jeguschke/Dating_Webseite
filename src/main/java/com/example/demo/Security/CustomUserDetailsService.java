package com.example.demo.Security;

import com.example.demo.LogIn.LogIn;
import com.example.demo.LogIn.LogInRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// von Eric Jeguschke

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private LogInRepository repository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        LogIn logIn = repository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Benutzer nicht gefunden"));
        return User.builder()
                .username(logIn.getEmail())
                .password(logIn.getPasswort())
                .roles(logIn.getRole())
                .build();
    }

}
