package com.app.mediconnect.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="laborder")
public class LabOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Patient patient;
    private Doctor doctor;

    private String testName;
    private String status;

    private LocalDateTime orderDate;

    private String notes;
}
