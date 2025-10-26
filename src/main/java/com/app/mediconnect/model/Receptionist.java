package com.app.mediconnect.model;

import jakarta.persistence.*;

@Entity
@Table(name="receptionist")
public class Receptionist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private User user;

    private String firstName;
    private String lastName;

    private String deskNumber;
}
