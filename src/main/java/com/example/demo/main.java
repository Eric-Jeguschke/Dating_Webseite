package com.example.demo;

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.LogIn.Login;
import com.example.demo.LogIn.LoginRepository;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import javax.xml.crypto.dsig.spec.XPathType;

@SpringBootApplication
public class main {
	public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);

        Login david = Login.loginDaten("Beispiele@rp.de", "123");

        Login manuel = Login.loginDaten("Mustermann@gmail.com", "1234");

        LoginRepository login_datenRepository = applicationContext.getBean(LoginRepository.class);
        ChatRepository chat_datenRepository = applicationContext.getBean(ChatRepository.class);

        login_datenRepository.save(david);
        login_datenRepository.save(manuel);

        NutzerProfil nutzer1 = NutzerProfil.nutzerProfil("david", "Neu", 20, "Männlich", "Köln", david);

        NutzerProfil nutzer2 = NutzerProfil.nutzerProfil("manuel", "Kretsch", 22, "Männlich", "Köln", manuel);

        NutzerProfilRepository nutzerProfilRepository = applicationContext.getBean(NutzerProfilRepository.class);

        nutzerProfilRepository.save(nutzer1);
        nutzerProfilRepository.save(nutzer2);

        NutzerFilter filter1 = NutzerFilter.filter("liebe", "Männlich", "Köln", 10, 30, nutzer1);
        NutzerFilter filter2 = NutzerFilter.filter("liebe", "Männlich", "Köln", 10, 30, nutzer2);

        NutzerFilterRepository nutzerFilterRepository = applicationContext.getBean(NutzerFilterRepository.class);

        nutzerFilterRepository.save(filter1);
        nutzerFilterRepository.save(filter2);


        if (chat_datenRepository.findById(1).isEmpty()) {
            Chat chat = new Chat();
            chat_datenRepository.save(chat);
        }
        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());
        System.out.println(chat_datenRepository.findById(1));
        chat_datenRepository.findAll().forEach(System.out::println);
	}
}