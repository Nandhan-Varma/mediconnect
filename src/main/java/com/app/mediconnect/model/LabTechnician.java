package com.app.mediconnect.model;

import jakarta.persistence.*;

@Entity
@Table(name="lab_technician")
public class LabTechnician {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private User user;

    private String firstName;
    private String lastName;

    private String department;
}
