package com.proyectobbackenduniremington2026.controller;

import com.proyectobbackenduniremington2026.model.ServicioPrestado;
import com.proyectobbackenduniremington2026.repository.ServicioPrestadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/servicios-prestados") 
@CrossOrigin(origins = "http://localhost:4200") // Permite la entrada de Angular
public class ServicioPrestadoController {

    @Autowired
    private ServicioPrestadoRepository servicioPrestadoRepository;

    // 1. Obtener todos los registros (GET)
    @GetMapping
    public List<ServicioPrestado> listarTodos() {
        return servicioPrestadoRepository.findAll();
    }

    // 2. Crear un nuevo registro en la BD (POST) - ¡ESTE ES EL QUE ACTIVA TU BOTÓN!
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ServicioPrestado servicio) {
        try {
            return ResponseEntity.ok(servicioPrestadoRepository.save(servicio));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Error al crear: " + e.getMessage()));
        }
    }

    // 3. Actualizar un registro existente (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<ServicioPrestado> actualizar(@PathVariable Long id, @RequestBody ServicioPrestado servicioDetalles) {
        return servicioPrestadoRepository.findById(id)
                .map(servicio -> {
                    servicio.setServicio(servicioDetalles.getServicio());
                    servicio.setFacultad(servicioDetalles.getFacultad());
                    servicio.setBeneficiario(servicioDetalles.getBeneficiario());
                    servicio.setDocumento(servicioDetalles.getDocumento());
                    servicio.setMunicipio(servicioDetalles.getMunicipio());
                    servicio.setFecha(servicioDetalles.getFecha());
                    servicio.setResponsable(servicioDetalles.getResponsable());
                    servicio.setEstado(servicioDetalles.getEstado());
                    servicio.setObservaciones(servicioDetalles.getObservaciones());
                    ServicioPrestado actualizado = servicioPrestadoRepository.save(servicio);
                    return ResponseEntity.ok(actualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    // 4. Eliminar un registro de la BD (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return servicioPrestadoRepository.findById(id)
                .map(servicio -> {
                    servicioPrestadoRepository.delete(servicio);
                    return ResponseEntity.ok().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}