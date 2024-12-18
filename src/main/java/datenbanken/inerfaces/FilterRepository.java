package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.Filter;
import com.example.demo2.datenbanken.klassen.LoginDaten;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilterRepository extends CrudRepository<Filter, String> {
}
