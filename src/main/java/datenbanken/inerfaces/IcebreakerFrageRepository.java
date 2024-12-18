package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.IceBreakerFrage;
import com.example.demo2.datenbanken.klassen.LoginDaten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IcebreakerFrageRepository extends CrudRepository<IceBreakerFrage, String> {
}
