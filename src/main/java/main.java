import com.example.demo.LogIn.LoginDaten;
import com.example.demo.LogIn.LoginDatenRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class main {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);

        LoginDaten david = new LoginDaten();
        david.seteMail("Beispiele@rp.de");
        david.setPasswort("123");

        LoginDaten manuel = new LoginDaten();
        manuel.seteMail("Mustermann@gmail.com");
        manuel.setPasswort("1234");

        LoginDatenRepository login_datenRepository = applicationContext.getBean(LoginDatenRepository.class);

        System.out.println(login_datenRepository.findById("Beispiele@rp.de").get());

    }
}