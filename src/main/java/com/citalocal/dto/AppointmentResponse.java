package com.citalocal.dto;

import com.citalocal.entity.Client;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.time.LocalTime;



public record AppointmentResponse (

        Long id,
        LocalDate date,
        LocalTime time,
        Long cleaningServiceId,
        String status,
        String notes,
        Long clientId
) {

}
