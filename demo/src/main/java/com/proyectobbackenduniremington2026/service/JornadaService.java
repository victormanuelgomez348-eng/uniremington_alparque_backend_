package com.proyectobbackenduniremington2026.service;

import com.proyectobbackenduniremington2026.model.Jornada;
import com.proyectobbackenduniremington2026.repository.JornadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JornadaService {

    @Autowired
    private JornadaRepository repository;

    public Jornada guardar(Jornada jornada) {
        return repository.save(jornada);
    }

    public List<Jornada> listar() {
        return repository.findAll();
    }
}