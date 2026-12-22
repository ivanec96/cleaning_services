package com.citalocal.dto;

import com.citalocal.entity.Appointment;
import jakarta.persistence.OneToMany;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public record CleaningServiceRequest(

        String name,
        String description,
        BigDecimal price,
        int duration

) {
}
