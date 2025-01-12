package com.example.demo;

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.LogIn.Login;
import com.example.demo.LogIn.LoginRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Optional;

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

        if (chat_datenRepository.findById(1).isEmpty()) {
                Chat chat = new Chat();
                chat_datenRepository.save(chat);
        }

        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());
        System.out.println(chat_datenRepository.findById(1));
        chat_datenRepository.findAll().forEach(System.out::println);
	}
}