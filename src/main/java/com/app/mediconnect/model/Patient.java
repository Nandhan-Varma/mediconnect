package com.app.mediconnect.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private User user;

    private String firstname;
    private String lastname;

    private LocalDate dateOfBirth;

    private String gender;
    private String contactNumber;

    private String address;
}
