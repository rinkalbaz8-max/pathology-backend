package com.pathology.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {

    private Long id;

    private String patientCode;

    private String patientName;

    private Integer age;

    private String gender;

    private String mobile;

    private String address;

}