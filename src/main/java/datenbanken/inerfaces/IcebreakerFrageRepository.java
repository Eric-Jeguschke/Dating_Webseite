package datenbanken.inerfaces;

import datenbanken.klassen.IceBreakerFrage;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IcebreakerFrageRepository extends CrudRepository<IceBreakerFrage, String> {
}
