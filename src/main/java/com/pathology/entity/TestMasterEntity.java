package com.pathology.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "test_master")
@Data
public class TestMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String testCode;

    private String testName;

    private String category;

    private Double price;

    private String normalRange;

    private String unit;

    private Boolean active = true;
}