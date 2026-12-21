package com.citalocal.repository;

import com.citalocal.entity.CleaningService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CleaningRepository extends JpaRepository<CleaningService, Long> {
}
