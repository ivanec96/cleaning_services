package com.citalocal.repository;

import com.citalocal.entity.CleaningService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CleaningServiceRepository extends JpaRepository<CleaningService, Long> {

    boolean existsByName(String name );
}
