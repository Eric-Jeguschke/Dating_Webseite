
import datenbanken.inerfaces.LoginDatenRepository;
import datenbanken.klassen.LoginDaten;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Demo2Application {

	public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Demo2Application.class, args);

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
