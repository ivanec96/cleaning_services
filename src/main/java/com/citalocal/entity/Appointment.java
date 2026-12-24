package com.citalocal.entity;


import com.citalocal.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate date;
    private LocalTime time;
    @ManyToOne
    @JoinColumn(name="cleaning_service_id")
    private CleaningService cleaningService;
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;
    private String notes;
    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;
}
