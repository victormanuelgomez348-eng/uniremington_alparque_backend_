package com.proyectobbackenduniremington2026.model;

import jakarta.persistence.*;
import lombok.Data; // Requiere la dependencia Lombok que ya tienes en el pom.xml

@Data // Esto genera automáticamente todos los getters, setters, toString, etc.
@Entity
@Table(name = "docentes")
public class Docente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false)
    private String apellido;
    
    @Column(nullable = false, unique = true)
    private String documento; // ¡Obligatorio!
    
    @Column(name = "correo_institucional", nullable = false, unique = true)
    private String correoInstitucional;
    
    private String facultad;
    private String especialidad;
    
    @Column(name = "contrasena_acceso", nullable = false)
    private String contrasenaAcceso;
    
    private String estado;
}