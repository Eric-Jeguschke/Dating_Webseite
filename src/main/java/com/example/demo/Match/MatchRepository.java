package com.example.demo.Match;

//Autor: Philip Neugebauer

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchRepository extends CrudRepository<Match, String> {
}
