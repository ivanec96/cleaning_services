package com.citalocal.dto;

import java.math.BigDecimal;

public record CleaningServiceResponse (
        long id,
        String name,
        String description,
        BigDecimal price,
        int duration
){
}
