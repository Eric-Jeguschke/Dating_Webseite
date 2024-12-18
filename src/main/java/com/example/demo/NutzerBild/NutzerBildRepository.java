package com.example.demo.NutzerBild;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutzerBildRepository extends CrudRepository<NutzerBild, String> {
}
