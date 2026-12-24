package com.citalocal.dto;

import com.citalocal.entity.Client;
import com.citalocal.enums.AppointmentStatus;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.time.LocalTime;



public record AppointmentResponse (

        long id,
        LocalDate date,
        LocalTime time,
        long cleaningServiceId,
        AppointmentStatus status,
        String notes,
        long clientId
) {

}
