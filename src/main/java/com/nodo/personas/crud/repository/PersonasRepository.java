package com.nodo.personas.crud.repository;

import com.nodo.personas.crud.model.Personas;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonasRepository extends CrudRepository<Personas, Integer> {
}
