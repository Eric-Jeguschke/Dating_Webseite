import datenbanken.inerfaces.LoginDatenRepository;
import datenbanken.klassen.LoginDaten;
import jakarta.el.BeanNameResolver;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class main {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);


    }
}