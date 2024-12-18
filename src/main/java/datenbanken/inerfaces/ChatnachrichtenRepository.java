package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.Chatnachrichten;
import com.example.demo2.datenbanken.klassen.LoginDaten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatnachrichtenRepository extends CrudRepository<Chatnachrichten, String> {
}
