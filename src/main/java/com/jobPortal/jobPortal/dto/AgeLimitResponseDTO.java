package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgeLimitResponseDTO {
    private String id;
    private Integer minAge;
    private Integer maxAge;
    private String description;
    private Map<String, Object> additionalLimit;
    private Boolean isActive;
}
