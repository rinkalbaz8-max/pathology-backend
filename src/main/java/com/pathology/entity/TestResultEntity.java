package com.pathology.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "test_result")
@Data
public class TestResultEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String resultValue;

    private String remarks;

    private LocalDateTime resultDate;

    @OneToOne
    @JoinColumn(name = "order_detail_id")
    private TestOrderDetailEntity orderDetail;
    
    private String technicalNotes;

    private Boolean completed = false;
}