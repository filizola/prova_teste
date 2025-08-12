package com.filizola.repository;

import com.filizola.entity.Planta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PlantaRepository extends JpaRepository<Planta, Long> {
    boolean existsByCodigo(String codigo);
    Optional<Planta> findByCodigo(String codigo);
}