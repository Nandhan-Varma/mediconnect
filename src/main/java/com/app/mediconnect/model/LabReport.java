package com.app.mediconnect.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="lab_report")
public class LabReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LabOrder labOrder;
    private LabTechnician technician;

    private LocalDateTime reportDate;
    private String resultSummary;
    private String reportFileUrl;


}
