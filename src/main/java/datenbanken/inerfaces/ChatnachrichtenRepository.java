package datenbanken.inerfaces;

import datenbanken.klassen.Chatnachrichten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatnachrichtenRepository extends CrudRepository<Chatnachrichten, String> {
}
