package datenbanken.inerfaces;

import datenbanken.klassen.NutzerProfil;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerProfilRepository extends CrudRepository<NutzerProfil, String> {
}
