package com.pathology.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.pathology.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "test_order")
@Data
public class TestOrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime orderDate;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Double totalAmount;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;

    @OneToMany(mappedBy = "testOrder",
            cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<TestOrderDetailEntity> orderDetails;
}