package com.example.demo;

import com.example.demo.LogIn.Login;
import com.example.demo.LogIn.LoginRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo2Application {

	public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Demo2Application.class, args);

        Login david = new Login();
        david.seteMail("Beispiele@rp.de");
        david.setPasswort("123");

        Login manuel = new Login();
        manuel.seteMail("Mustermann@gmail.com");
        manuel.setPasswort("1234");



        LoginRepository login_datenRepository = applicationContext.getBean(LoginRepository.class);

        login_datenRepository.save(david);
        login_datenRepository.save(manuel);

        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());
	}

}
