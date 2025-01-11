package com.example.demo.Match;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends CrudRepository<Match, String> {

    @Query("SELECT np FROM Match m JOIN NutzerProfil np ON m.nutzerID1 = np.nutzerID " +
            "WHERE m.nutzerID2 = -1 " +
            "AND np.alterNutzer BETWEEN :alterVon AND :alterBis " +
            "AND np.geschlecht = :geschlecht " +
            "AND np.wohnort = :wohnort")
    public NutzerProfil findNutzerOhneMatchUndFilter(
            @Param("alterVon") int alterVon,
            @Param("alterBis") int alterBis,
            @Param("geschlecht") String geschlecht,
            @Param("wohnort") String wohnort
    );

    public void deleteMatchByNutzerID1(int NutzerID1);


}
