package com.jobPortal.jobPortal.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VacancyRequestDTO {
    private Integer totalPost;
    private String notificationNumber;
    private String department;
    private String recruitmentBoard;
    private String description;

    @Valid
    private List<VacancyElgCriteriaRequestDTO> eligibilityCriteria;
}
