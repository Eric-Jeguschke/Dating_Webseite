package com.example.demo.IceBreakerFrage;

//Autor: Eric Jeguschke

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IceBreakerFrageRepository extends CrudRepository<IceBreakerFrage, Integer> {

}
