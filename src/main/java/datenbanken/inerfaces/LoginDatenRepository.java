package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.LoginDaten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginDatenRepository extends CrudRepository<LoginDaten, String> {
    //Optional<LoginDaten> findByEMail(String eMail);
}
