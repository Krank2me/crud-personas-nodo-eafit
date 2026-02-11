package com.nodo.personas.crud.serviceImpl;

import com.nodo.personas.crud.model.Personas;
import com.nodo.personas.crud.repository.PersonasRepository;
import com.nodo.personas.crud.service.PersonasService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class IPersonasServive implements PersonasService {

    @Autowired
    PersonasRepository personasRepository;

    @Override
    public List<Personas> getAllPersonas() {
        return (List<Personas>)personasRepository.findAll();
    }
}
