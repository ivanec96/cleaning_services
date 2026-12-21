package com.citalocal.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentRequest (
        @NotNull(message = "Fecha de cita no valida. Elija otra fecha")
        LocalDate date,
        @NotNull(message = "Hota de cita ocupada. Elija otra")
        LocalTime time,
        Long cleaningServiceId,
        String status,
        String notes,
        Long clientId
){

}
