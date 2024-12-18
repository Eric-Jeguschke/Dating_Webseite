package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.LoginDaten;
import com.example.demo2.datenbanken.klassen.Matches;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchesRepository extends CrudRepository<Matches, String> {
}
