package com.proyectobbackenduniremington2026.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "servicios_prestados")
@Data
public class ServicioPrestado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String servicio;
    private String facultad;
    private String beneficiario;
    private String documento;
    private String municipio;
    private String fecha;
    private String responsable;
    private String estado;
    private String tipo_servicio;
    private Long beneficiario_id;
    private String facultad_responsable;
    private String tipo_atencion;
    private String tiempo_atencion;
    private String descripcion_atencion;
    private String resultado;
    private String observaciones;
    private String evidencias_url;
}