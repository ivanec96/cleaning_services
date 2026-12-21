package com.citalocal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String firstName;
    private String lastName;
    private String mail;
    private String phone;
    private LocalDate birthDate;
    @OneToMany(mappedBy = "client")
    private List<Appointment> appointment = new ArrayList<>();
}
