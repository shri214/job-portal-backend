package com.jobPortal.jobPortal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ImpDateResponseDTO {
    private String id;
    private String startDate;
    private String lastDate;
    private Boolean isExtended;
    private String extendDate;
    private Map<String, Object> additionalDates;
    private Boolean isActive;
}
