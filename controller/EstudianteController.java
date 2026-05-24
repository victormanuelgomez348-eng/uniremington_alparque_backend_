package com.proyectobbackenduniremington2026.controller;

import com.proyectobbackenduniremington2026.model.Estudiante;
import com.proyectobbackenduniremington2026.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "http://localhost:4200")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    // Obtener la lista completa de estudiantes
    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.obtenerTodos());
    }

    // Registrar un nuevo estudiante desde el formulario de Angular
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Estudiante estudiante) {
        try {
            Estudiante guardado = estudianteService.guardar(estudiante);
            System.out.println("✅ Estudiante guardado: " + guardado.getNombre());
            return ResponseEntity.status(201).body(guardado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error al guardar estudiante: " + e.getMessage()));
        }
    }

    // Eliminar un acceso por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error al eliminar estudiante: " + e.getMessage()));
        }
    }
}