import com.example.demo.LogIn.Login;
import com.example.demo.LogIn.LoginRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class main {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);

        Login david = new Login();
        david.seteMail("Beispiele@rp.de");
        david.setPasswort("123");

        Login manuel = new Login();
        manuel.seteMail("Mustermann@gmail.com");
        manuel.setPasswort("1234");

        LoginRepository login_datenRepository = applicationContext.getBean(LoginRepository.class);

        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());

    }
}