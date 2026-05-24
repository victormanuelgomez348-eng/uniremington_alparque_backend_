package com.proyectobbackenduniremington2026.controller;

import com.proyectobbackenduniremington2026.model.Docente;
import com.proyectobbackenduniremington2026.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/docentes")
@CrossOrigin(origins = "http://localhost:4200")
public class DocenteController {

    @Autowired
    private DocenteRepository repo;

    @GetMapping
    public List<Docente> listar() { return repo.findAll(); }

    @PostMapping
    public Docente guardar(@RequestBody Docente docente) { return repo.save(docente); }
}