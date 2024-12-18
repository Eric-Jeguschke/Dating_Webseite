package com.example.demo;

import com.example.demo.LogIn.LoginDaten;
import com.example.demo.LogIn.LoginDatenRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo2Application {

	public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Demo2Application.class, args);

        LoginDaten david = LoginDaten.loginDaten("Beispiele@rp.de", "123");

        LoginDaten manuel = LoginDaten.loginDaten("Mustermann@gmail.com", "1234");

        LoginDatenRepository login_datenRepository = applicationContext.getBean(LoginDatenRepository.class);

        login_datenRepository.save(david);
        login_datenRepository.save(manuel);

        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());
	}

}
