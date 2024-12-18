package datenbanken.inerfaces;

import datenbanken.klassen.NutzerBild;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerBildRepository extends CrudRepository<NutzerBild, String> {
}
