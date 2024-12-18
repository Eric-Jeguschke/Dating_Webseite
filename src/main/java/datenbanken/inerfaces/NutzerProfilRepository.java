package datenbanken.inerfaces;

import com.example.demo2.datenbanken.klassen.LoginDaten;
import com.example.demo2.datenbanken.klassen.NutzerProfil;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerProfilRepository extends CrudRepository<NutzerProfil, String> {
}
