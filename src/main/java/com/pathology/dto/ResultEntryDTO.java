package com.pathology.dto;

import lombok.Data;

@Data
public class ResultEntryDTO {

    private Long orderDetailId;

    private String resultValue;

    private String remarks;
    
     private String technicalNotes;

	 private Boolean completed;
}