package com.jobPortal.jobPortal.dto;

import com.jobPortal.jobPortal.enums.ExamPattern;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateJobRequestDTO {
    @NotNull(message = "job name is required")
    private String jobName;

    @NotNull(message = "jd is required")
    private String jobDescription;

    private String notificationNumber;
    private String department;
    private String organization;
    private ExamPattern examPattern;
    private List<String> sources;

    @Valid
    private ImpDateRequestDTO impDateRequestDTO;

    @Valid
    private FeesRequestDTO feesRequestDTO;

    @Valid
    private AgeLimitRequestDTO ageLimitRequestDTO;


    @Valid
    private VacancyRequestDTO vacancyRequestDTO;
}
