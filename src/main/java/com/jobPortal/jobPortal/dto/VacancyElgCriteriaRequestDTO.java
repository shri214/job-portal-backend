package com.jobPortal.jobPortal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VacancyElgCriteriaRequestDTO {
    @NotBlank(message = "Post name is required")
    private String postName;

    @NotNull(message = "Number of posts is required")
    private Integer noOfPost;

    private String postCode;
    private String grade;
    private String payScale;
    private String eligibility;
    private String specialRequirements;
    private String remarks;
    private Integer displayOrder;
}
