package com.example.demo.Match;

//Autor: Philip Neugebauer

import com.example.demo.Chat.Chat;
import com.example.demo.NutzerProfil.NutzerProfil;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends CrudRepository<Match, Integer> {

    @Query("SELECT m FROM Match m WHERE m.nutzerID2 = -1")
    public List<Match> findMatchOhneZweitenNutzer();

    public void deleteMatchByNutzerID1(int NutzerID1);


    List<Match> findByNutzerID1(int nutzerID1);

    List<Match> findByNutzerID2(int nutzerID2);

    Match findByChat(Chat chat);
}
