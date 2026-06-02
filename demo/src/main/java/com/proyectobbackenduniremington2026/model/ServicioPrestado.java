package com.proyectobbackenduniremington2026.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "servicios_prestados")
public class ServicioPrestado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "servicio") private String servicio;
    @Column(name = "facultad") private String facultad;
    @Column(name = "beneficiario") private String beneficiario;
    @Column(name = "documento") private String documento;
    @Column(name = "municipio") private String municipio;
    @Column(name = "fecha") private LocalDate fecha;
    @Column(name = "departamento") private String departamento;
    @Column(name = "barrio") private String barrio;
    @Column(name = "contacto") private String contacto;
    @Column(name = "tiempo_atencion") private String tiempoAtencion;
    @Column(name = "responsable") private String estudiante;

    // Getters y Setters (Generados automáticamente)
    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }
    public String getFacultad() { return facultad; }
    public void setFacultad(String facultad) { this.facultad = facultad; }
    public String getBeneficiario() { return beneficiario; }
    public void setBeneficiario(String beneficiario) { this.beneficiario = beneficiario; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public String getBarrio() { return barrio; }
    public void setBarrio(String barrio) { this.barrio = barrio; }
    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public String getTiempoAtencion() { return tiempoAtencion; }
    public void setTiempoAtencion(String tiempoAtencion) { this.tiempoAtencion = tiempoAtencion; }
    public String getEstudiante() { return estudiante; }
    public void setEstudiante(String estudiante) { this.estudiante = estudiante; }
}