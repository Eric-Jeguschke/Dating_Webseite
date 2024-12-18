package com.example.demo.NutzerFilter;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerFilterRepository extends CrudRepository<NutzerFilter, String> {
}
