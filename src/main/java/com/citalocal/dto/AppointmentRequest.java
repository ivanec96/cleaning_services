package com.citalocal.dto;

import com.citalocal.enums.AppointmentStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentRequest (
        @NotNull(message = "Fecha de cita no valida. Elija otra fecha")
        @FutureOrPresent(message = "La cita debe tener una fecha adecuada")
        LocalDate date,
        @NotNull(message = "La hora debe ser valida")
        LocalTime time,
        @NotNull(message = "Debes introducir al menos un servicio")
        @Positive
        Long cleaningServiceId,
        AppointmentStatus status,
        String notes,
        @NotNull(message = "Debes introducir un cliente")
        @Positive
        Long clientId
){

}
