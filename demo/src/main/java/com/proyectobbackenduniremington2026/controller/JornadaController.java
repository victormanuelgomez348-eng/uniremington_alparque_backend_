package com.proyectobbackenduniremington2026.controller;

import com.proyectobbackenduniremington2026.model.Jornada;
import com.proyectobbackenduniremington2026.service.JornadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/jornadas")
public class JornadaController {

    @Autowired
    private JornadaService service;

    @GetMapping
    public List<Jornada> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Jornada jornada) {
        try {
            Jornada guardada = service.guardar(jornada);
            return ResponseEntity.ok(guardada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error al guardar jornada: " + e.getMessage()));
        }
    }
}
