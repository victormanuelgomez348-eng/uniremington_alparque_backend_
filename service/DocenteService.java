package com.proyectobbackenduniremington2026.service;

import com.proyectobbackenduniremington2026.model.Docente;
import com.proyectobbackenduniremington2026.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    public Docente autenticar(String correo, String password) {
        return docenteRepository.findByCorreoInstitucional(correo)
            .filter(d -> d.getContrasenaAcceso().equals(password))
            .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));
    }
}