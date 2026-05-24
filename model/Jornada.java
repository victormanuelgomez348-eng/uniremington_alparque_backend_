package com.proyectobbackenduniremington2026.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "jornadas")
@Data // Si usas Lombok, si no, genera los Getters y Setters manualmente
public class Jornada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreSolicitante;
    private String tipoJornada;
    private String descripcion;
    private String fecha;
}