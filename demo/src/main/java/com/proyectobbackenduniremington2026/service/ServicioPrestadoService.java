package com.proyectobbackenduniremington2026.service;

import com.proyectobbackenduniremington2026.model.ServicioPrestado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para gestionar las operaciones de base de datos de ServicioPrestado.
 * Hereda de JpaRepository para tener métodos CRUD básicos (save, findAll, delete, etc.)
 */
@Repository
public interface ServicioPrestadoService extends JpaRepository<ServicioPrestado, Long> {

    /**
     * Consulta JPQL para obtener el conteo de servicios agrupados por municipio.
     * Esta consulta es necesaria para alimentar el Dashboard e indicadores.
     * * @return Una lista de arreglos donde cada arreglo contiene [municipio, total]
     */
    @Query("SELECT s.municipio, COUNT(s) FROM ServicioPrestado s GROUP BY s.municipio")
    List<Object[]> countByCobertura();

}