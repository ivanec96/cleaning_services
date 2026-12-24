package com.citalocal.repository;

import com.citalocal.entity.CleaningService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface CleaningServiceRepository extends JpaRepository<CleaningService, Long> {

    // Verificar que no se introducen dos servicios con el mismo nombre
    boolean existsByName(String name );

    List<CleaningService> findByPriceGreaterThan (BigDecimal price);
    List<CleaningService> findByPriceLessThan (BigDecimal price);
}
