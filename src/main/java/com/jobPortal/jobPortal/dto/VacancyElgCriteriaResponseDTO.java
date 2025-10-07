package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VacancyElgCriteriaResponseDTO {
    private String id;
    private String postName;
    private Integer noOfPost;
    private String postCode;
    private String grade;
    private String payScale;
    private String eligibility;
    private String specialRequirements;
    private String remarks;
    private Integer displayOrder;
    private Boolean isActive;
}