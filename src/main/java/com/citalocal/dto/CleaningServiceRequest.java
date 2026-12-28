package com.citalocal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CleaningServiceRequest(

        @NotBlank(message = "Nombre del servicio no valido")
        String name,
        String description,
        @NotNull(message = "Introduce un precio")
        @Positive(message = "Precio mayor de 0")
        BigDecimal price,
        @Positive(message = "Duración mayor a 0. Debes indicar en minutos")
        Integer duration

) {
}
