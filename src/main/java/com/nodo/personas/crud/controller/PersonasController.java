package com.nodo.personas.crud.controller;

import com.nodo.personas.crud.model.Personas;
import com.nodo.personas.crud.service.PersonasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/personas")
public class PersonasController {

    @Autowired
    private PersonasService personasService;

    @GetMapping
    public List<Personas> getAllPersonas() {
        return personasService.getAllPersonas();
    }
}
