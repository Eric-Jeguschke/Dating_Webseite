package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.Chat;
import com.example.demo2.datenbanken.klassen.LoginDaten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRepository extends CrudRepository<Chat, String> {
}
