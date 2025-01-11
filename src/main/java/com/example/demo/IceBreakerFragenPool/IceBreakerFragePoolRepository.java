package com.example.demo.IceBreakerFragenPool;

//Autor: Eric Jeguschke

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IceBreakerFragePoolRepository extends CrudRepository<IceBreakerFragePool, Integer> {

    @Query("SELECT MAX(f.iceBreakerFragePoolID) FROM IceBreakerFragePool f")
    Integer findMaxId();
}