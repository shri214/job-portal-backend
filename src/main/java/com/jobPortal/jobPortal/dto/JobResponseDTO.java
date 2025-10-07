package com.jobPortal.jobPortal.dto;

import com.jobPortal.jobPortal.enums.ExamPattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobResponseDTO {
    private String id;
    private String jobName;
    private String jobDescription;
    private String notificationNumber;
    private String department;
    private String organization;
    private ExamPattern examPattern;
    private Boolean isActive;
    private List<String> sources;
    private Instant createdAt;
    private Instant updatedAt;

    private ImpDateResponseDTO importantDates;
    private FeesResponseDTO fees;
    private AgeLimitResponseDTO ageLimit;
    private VacancyResponseDTO vacancy;
}
