package com.citalocal.entity;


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
    private String status;
    private String notes;
    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;
}
