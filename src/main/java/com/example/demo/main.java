package com.example.demo;

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.LogIn.LogIn;
import com.example.demo.LogIn.LogInRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class main {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);
        //dummyDaten(applicationContext);
        //dummyChat(applicationContext);
    }

    public static void dummyDaten(ConfigurableApplicationContext applicationContext) {
        LogIn david = LogIn.logInDaten("123", "123");

        LogIn manuel = LogIn.logInDaten("123", "1234");

        LogInRepository login_datenRepository = applicationContext.getBean(LogInRepository.class);


        login_datenRepository.save(david);
        login_datenRepository.save(manuel);

        NutzerProfil nutzer1 = NutzerProfil.nutzerProfil("david", "Neu", 20, "Freunde", "Männlich", "Köln", david);

        NutzerProfil nutzer2 = NutzerProfil.nutzerProfil("manuel", "Kretsch", 22, "Freunde", "Männlich", "Köln", manuel);

        NutzerProfilRepository nutzerProfilRepository = applicationContext.getBean(NutzerProfilRepository.class);

        nutzerProfilRepository.save(nutzer1);
        nutzerProfilRepository.save(nutzer2);

        //NutzerFilter filter1 = NutzerFilter.filter("liebe", "Männlich", "Köln", 10, 30, nutzer1);
        //NutzerFilter filter2 = NutzerFilter.filter("liebe", "Männlich", "Köln", 10, 30, nutzer2);

        //NutzerFilterRepository nutzerFilterRepository = applicationContext.getBean(NutzerFilterRepository.class);

        //nutzerFilterRepository.save(filter1);
        //nutzerFilterRepository.save(filter2);
    }

    public static void dummyChat(ConfigurableApplicationContext applicationContext) {
        ChatRepository chat_datenRepository = applicationContext.getBean(ChatRepository.class);
        if (chat_datenRepository.findById(1).isEmpty()) {
            Chat chat = new Chat();
            chat_datenRepository.save(chat);
        }
    }
}