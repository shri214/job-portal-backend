package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VacancyResponseDTO {
    private String id;
    private Integer totalPost;
    private String notificationNumber;
    private String department;
    private String recruitmentBoard;
    private String description;
    private Boolean isActive;
    private List<VacancyElgCriteriaResponseDTO> eligibilityCriteria;
}
