package com.pathology.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {

    private Long patientId;

    private List<Long> testIds;
}