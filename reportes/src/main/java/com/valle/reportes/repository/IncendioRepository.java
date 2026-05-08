package com.valle.reportes.repository;

import com.valle.reportes.model.Incendio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncendioRepository extends JpaRepository<Incendio, Long> {
    // Esto hereda todas las funciones para guardar, borrar y buscar incendios.
}
