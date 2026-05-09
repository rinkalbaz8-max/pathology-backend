package com.pathology.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "patient")
@Data
public class PatientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientCode;

    private String patientName;

    private Integer age;

    private String gender;

    private String mobile;

    private String address;
}