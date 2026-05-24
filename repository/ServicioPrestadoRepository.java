package com.proyectobbackenduniremington2026.repository;

import com.proyectobbackenduniremington2026.model.ServicioPrestado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioPrestadoRepository extends JpaRepository<ServicioPrestado, Long> {

    @Query("SELECT s.municipio, COUNT(s) FROM ServicioPrestado s GROUP BY s.municipio")
    List<Object[]> countByCobertura();

    // Buscador por nombre de servicio para filtros.
    List<ServicioPrestado> findByServicio(String servicio);
}
