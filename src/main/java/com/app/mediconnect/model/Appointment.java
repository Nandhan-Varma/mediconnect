package com.app.mediconnect.model;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@Entity
@Table(name="appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Autowired
    private Patient patient;
    @Autowired
    private Doctor doctor;

    private Receptionist createdBy;
    private LocalDateTime appointmentDateTime;

    private String reasonForVisit;
    private String status;
}
