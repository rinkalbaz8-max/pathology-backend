package com.pathology.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "test_order_detail")
@Data
public class TestOrderDetailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonBackReference
    private TestOrderEntity testOrder;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private TestMasterEntity testMaster;
}